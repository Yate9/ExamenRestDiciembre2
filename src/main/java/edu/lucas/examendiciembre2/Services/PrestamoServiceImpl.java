package edu.lucas.examendiciembre2.Services;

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
        return null;
    }

    @Override
    @Transactional
    public Optional<PrestamoResponseDTO> devolverPrestamoId(Long id) {
        return null;
    }

    private PrestamoResponseDTO convertirAResponseDTO(Prestamo prestamo) {
        return new PrestamoResponseDTO(prestamo.getId(), prestamo.getUsuario().getNombre(),
                prestamo.getLibro().getTitulo(), prestamo.getFecha(), prestamo.getDias());
    }
}
