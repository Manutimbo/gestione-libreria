package com.its.gestionelibreria.repository;

import com.its.gestionelibreria.entity.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LibroRepository extends JpaRepository<Libro, Long> {
    boolean existsByIsbn(String isbn);
    boolean existsByTitolo(String titolo);
    boolean existsByAutore(String autore);

    List<Libro> findByTitoloContainingIgnoreCase(String titolo);
    List<Libro> findByAutoreContainingIgnoreCase(String autore);

    Libro findByIsbn(String isbn);
}
