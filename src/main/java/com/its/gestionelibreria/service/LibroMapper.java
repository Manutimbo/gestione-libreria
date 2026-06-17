package com.its.gestionelibreria.service;

import com.its.gestionelibreria.dto.LibroDTO;
import com.its.gestionelibreria.entity.Libro;

public class LibroMapper {

    public static LibroDTO toDTO(Libro libro) {
        if (libro == null) return null;
        return LibroDTO.builder()
                .id(libro.getId())
                .titolo(libro.getTitolo())
                .autore(libro.getAutore())
                .isbn(libro.getIsbn())
                .categoria(libro.getCategoria())
                .annoPubblicazione(libro.getAnnoPubblicazione())
                .prezzo(libro.getPrezzo())
                .build();
    }

    public static Libro toEntity(LibroDTO dto) {
        if(dto == null ) return null;
        return Libro.builder()
                .id(dto.getId())
                .titolo(dto.getTitolo())
                .autore(dto.getAutore())
                .isbn(dto.getIsbn())
                .categoria(dto.getCategoria())
                .annoPubblicazione(dto.getAnnoPubblicazione())
                .prezzo(dto.getPrezzo())
                .build();

    }



}
