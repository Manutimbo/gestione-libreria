package com.its.gestionelibreria.service;

import com.its.gestionelibreria.dto.LibroDTO;
import com.its.gestionelibreria.entity.Libro;

import java.util.List;

public interface LibroService {

    List<LibroDTO> getAllLibri();

    LibroDTO getById(Long id);

    Libro createLibro(Libro libro);

    LibroDTO updateLibro(Long id, LibroDTO libroDTO);

    String delete(Long id);

    List<LibroDTO> cercaTitolo(String titolo);

    List<LibroDTO> cercaAutore(String autore);

    LibroDTO cercaIsbn(String isbn);
}
