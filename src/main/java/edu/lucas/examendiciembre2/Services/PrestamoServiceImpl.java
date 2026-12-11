package edu.lucas.examendiciembre2.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.lucas.examendiciembre2.Dtos.PrestamoRequestDTO;
import edu.lucas.examendiciembre2.Dtos.PrestamoResponseDTO;
import edu.lucas.examendiciembre2.Model.Entitys.Prestamo;
import edu.lucas.examendiciembre2.Model.Repositories.IPrestamoRepository;

@Service
public class PrestamoServiceImpl implements IPrestamoService {

    @Autowired
    IPrestamoRepository prestamoRepository;

    @Override
    public PrestamoResponseDTO crearPrestamo(PrestamoRequestDTO requestDTO) {
        Prestamo prestamo = new Prestamo(requestDTO.fecha(), requestDTO.dias(), requestDTO.usuarioId(),
                requestDTO.libroId());
        return null;
    }

}
