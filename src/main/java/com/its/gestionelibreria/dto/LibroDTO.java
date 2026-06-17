package com.its.gestionelibreria.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class LibroDTO {

    private Long id;
    private String titolo;
    private String autore;
    private String isbn;
    private String categoria;
    private Integer annoPubblicazione;
    private Double prezzo;
}
