package edu.lucas.examendiciembre2.Dtos;

import java.time.LocalDate;

public record PrestamoResponseDTO(Long id, String nombreUsuario, String tituloLibro, LocalDate fecha, Integer dias) {

}
