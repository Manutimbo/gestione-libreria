package com.its.gestionelibreria.controller;

import com.its.gestionelibreria.dto.LibroDTO;
import com.its.gestionelibreria.entity.Libro;
import com.its.gestionelibreria.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/libro")
public class LibroController {

    @Autowired private LibroService libroService;

    @GetMapping
    public List<LibroDTO> getAll(){
        return libroService.getAllLibri();
    }

    @GetMapping("/{id}")
    public LibroDTO getById(@PathVariable Long id) {
        return libroService.getById(id);
    }

    @GetMapping("/titolo")
    public List<LibroDTO> cercaTitolo (@RequestParam String titolo) {
        return libroService.cercaTitolo(titolo);
    }

    @GetMapping("/autore/{autore}")
    public List<LibroDTO> cercaAutore (@PathVariable String autore) {
        return libroService.cercaAutore(autore);
    }

    @GetMapping("/isbn/{isbn}")
    public LibroDTO cercaIsbn (@PathVariable String isbn) {
        return libroService.cercaIsbn(isbn);
    }

    @PostMapping("salva")
    public Libro createLibro(@RequestBody Libro libro) {
        return libroService.createLibro(libro);
    }

    @PutMapping("modifica/{id}")
    public LibroDTO updateLibro(@PathVariable Long id,@RequestBody LibroDTO libroDTO) {
        return libroService.updateLibro(id,libroDTO);
    }

    @DeleteMapping("elimina/{id}")
    public String deleteLibro(@PathVariable Long id ) {
        return libroService.delete(id);
    }

}
