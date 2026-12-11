package edu.lucas.examendiciembre2.Model.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.lucas.examendiciembre2.Model.Entitys.Prestamo;

public interface IPrestamoRepository extends JpaRepository<Prestamo, Long> {

    List<Prestamo> findByUsuarioId(Long usuarioId);
}
