package edu.lucas.examendiciembre2.Dtos;

import java.time.LocalDate;

public record PrestamoRequestDTO(Long usuarioId, Long libroId, LocalDate fecha, Integer dias) {

    public Long usuarioId() {
        return usuarioId;
    }

    public Long libroId() {
        return libroId;
    }

    public LocalDate fecha() {
        return fecha;
    }

    public Integer dias() {
        return dias;
    }

}
