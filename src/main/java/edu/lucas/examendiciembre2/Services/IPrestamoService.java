package edu.lucas.examendiciembre2.Services;

import edu.lucas.examendiciembre2.Dtos.PrestamoRequestDTO;
import edu.lucas.examendiciembre2.Dtos.PrestamoResponseDTO;

public interface IPrestamoService {
    PrestamoResponseDTO crearPrestamo(PrestamoRequestDTO requestDTO);
}
