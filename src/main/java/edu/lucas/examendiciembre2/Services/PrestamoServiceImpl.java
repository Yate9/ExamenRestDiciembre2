package edu.lucas.examendiciembre2.Services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.lucas.examendiciembre2.Dtos.PrestamoRequestDTO;
import edu.lucas.examendiciembre2.Dtos.PrestamoResponseDTO;
import edu.lucas.examendiciembre2.Model.Entitys.Libro;
import edu.lucas.examendiciembre2.Model.Entitys.Prestamo;
import edu.lucas.examendiciembre2.Model.Entitys.Usuario;
import edu.lucas.examendiciembre2.Model.Repositories.ILibroRepository;
import edu.lucas.examendiciembre2.Model.Repositories.IPrestamoRepository;
import edu.lucas.examendiciembre2.Model.Repositories.IUsuarioRepository;
import jakarta.transaction.Transactional;

@Service
public class PrestamoServiceImpl implements IPrestamoService {

    @Autowired
    IPrestamoRepository prestamoRepository;
    @Autowired
    ILibroRepository libroRepository;
    @Autowired
    IUsuarioRepository usuarioRepository;

    @Override
    @Transactional
    public PrestamoResponseDTO crearPrestamo(PrestamoRequestDTO requestDTO) {
        Optional<Libro> libro = libroRepository.findById(requestDTO.libroId());
        Optional<Usuario> usuario = usuarioRepository.findById(requestDTO.usuarioId());

        if (libro.isEmpty() || usuario.isEmpty()) {
            throw new IllegalArgumentException();
        }

        Prestamo prestamo = new Prestamo(requestDTO.fecha(), requestDTO.dias(), usuario.get(), libro.get());
        return convertirAResponseDTO(prestamoRepository.save(prestamo));
    }

    @Override
    @Transactional
    public List<PrestamoResponseDTO> devolverPrestamos() {
        List<Prestamo> prestamos = prestamoRepository.findAll();
        List<PrestamoResponseDTO> prestamosResponse = new ArrayList<>();

        for (Prestamo p : prestamos) {
            prestamosResponse.add(new PrestamoResponseDTO(p.getId(), p.getUsuario().getNombre(),
                    p.getLibro().getTitulo(), p.getFecha(), p.getDias()));
        }
        return prestamosResponse;
    }

    @Override
    @Transactional
    public PrestamoResponseDTO devolverPrestamoId(Long id) {
        Optional<Prestamo> prestamo = prestamoRepository.findById(id);

        if (prestamo.isEmpty()) {
            throw new IllegalArgumentException();
        }

        return new PrestamoResponseDTO(prestamo.get().getId(), prestamo.get().getUsuario().getNombre(),
                prestamo.get().getLibro().getTitulo(), prestamo.get().getFecha(), prestamo.get().getDias());
    }

    private PrestamoResponseDTO convertirAResponseDTO(Prestamo prestamo) {
        return new PrestamoResponseDTO(prestamo.getId(), prestamo.getUsuario().getNombre(),
                prestamo.getLibro().getTitulo(), prestamo.getFecha(), prestamo.getDias());
    }

    @Override
    public void eliminarPrestamo(Long id) {
        Optional<Prestamo> prestamo = prestamoRepository.findById(id);

        if (prestamo.isEmpty()) {
            throw new IllegalArgumentException();
        }

        prestamoRepository.deleteById(id);
        System.out.println("Prestamo borrado " + id);
    }
}
