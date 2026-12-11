package edu.lucas.examendiciembre2.Services;

import java.util.List;
import edu.lucas.examendiciembre2.Dtos.PrestamoRequestDTO;
import edu.lucas.examendiciembre2.Dtos.PrestamoResponseDTO;

public interface IPrestamoService {
    PrestamoResponseDTO crearPrestamo(PrestamoRequestDTO requestDTO);

    List<PrestamoResponseDTO> devolverPrestamos();

    PrestamoResponseDTO devolverPrestamoId(Long id);

    void eliminarPrestamo(Long id);
}
