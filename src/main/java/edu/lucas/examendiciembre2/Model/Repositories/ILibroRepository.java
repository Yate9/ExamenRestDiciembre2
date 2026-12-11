package edu.lucas.examendiciembre2.Model.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.lucas.examendiciembre2.Model.Entitys.Libro;

public interface ILibroRepository extends JpaRepository<Libro, Long> {

}
