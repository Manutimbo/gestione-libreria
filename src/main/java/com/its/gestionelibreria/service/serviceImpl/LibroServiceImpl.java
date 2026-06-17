package com.its.gestionelibreria.service.serviceImpl;

import com.its.gestionelibreria.dto.LibroDTO;
import com.its.gestionelibreria.entity.Libro;
import com.its.gestionelibreria.error.ErroreValidazioneException;
import com.its.gestionelibreria.error.RisorsaNonTrovataException;
import com.its.gestionelibreria.repository.LibroRepository;
import com.its.gestionelibreria.service.LibroMapper;
import com.its.gestionelibreria.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class LibroServiceImpl implements LibroService {

    @Autowired
    private LibroRepository libroRepository;


    @Override
    public List<LibroDTO> getAllLibri() {
        List<Libro> libri = libroRepository.findAll();
        List<LibroDTO> libriDTO = new ArrayList<>();
        for(Libro libro : libri) {
            libriDTO.add(LibroMapper.toDTO(libro));
        }
        return libriDTO;
    }

    @Override
    public LibroDTO getById(Long id) {
        Libro libro = libroRepository.findById(id).orElseThrow(()
                -> new RisorsaNonTrovataException("Libro con ID " + id + " non trovato"));

        return LibroMapper.toDTO(libro);
    }

    @Override
    public List<LibroDTO> cercaTitolo(String titolo) {
        List<Libro> libri = libroRepository.findByTitoloContainingIgnoreCase(titolo);
        List<LibroDTO> libriDTO = new ArrayList<>();

        for (Libro libro : libri) {
            libriDTO.add(LibroMapper.toDTO(libro));
        }
        return libriDTO;
    }

    @Override
    public List<LibroDTO> cercaAutore(String autore) {
        List<Libro> libri = libroRepository.findByAutoreContainingIgnoreCase(autore);
        List<LibroDTO> libriDTO = new ArrayList<>();

        for(Libro libro : libri) {
            libriDTO.add(LibroMapper.toDTO(libro));
        }
        return libriDTO;
    }

    @Override
    public LibroDTO cercaIsbn(String isbn) {
        Libro libro  = libroRepository.findByIsbn(isbn);

        if(libro == null) {
            throw new RisorsaNonTrovataException("Libro con ISBN " + isbn + " non trovato");
        }

        return LibroMapper.toDTO(libro);
    }

    @Override
    public Libro createLibro(Libro libro) {

        if (libroRepository.existsByIsbn(libro.getIsbn())) {
            throw new RisorsaNonTrovataException("Impossibile creare: l'ISBN " + libro.getIsbn() + " esiste già.");
        }
        if (libroRepository.existsByTitolo(libro.getTitolo())) {
            throw new RisorsaNonTrovataException("Impossibile creare: esiste già un libro con il titolo " + libro.getTitolo());
        }
        if (libroRepository.existsByAutore(libro.getAutore())) {
            throw new RisorsaNonTrovataException("Impossibile creare: esiste già un libro con l'autore " + libro.getTitolo());
        }


        return libroRepository.save(libro);
    }

    @Override
    public LibroDTO updateLibro(Long id, LibroDTO libroDTO) {
        Libro libro = libroRepository.findById(id).orElseThrow(()
                -> new RisorsaNonTrovataException("Libro inesistente"));

        gestoreValidazioni(libroDTO);

        libro.setTitolo(libroDTO.getTitolo());
        libro.setAutore(libroDTO.getAutore());
        libro.setIsbn(libroDTO.getIsbn());
        libro.setCategoria(libroDTO.getCategoria());
        libro.setAnnoPubblicazione(libroDTO.getAnnoPubblicazione());
        libro.setPrezzo(libroDTO.getPrezzo());

        Libro libroAggiornato = libroRepository.save(libro);
        return LibroMapper.toDTO(libroAggiornato) ;
    }

    @Override
    public String delete(Long id) {
        if(!libroRepository.existsById(id)) {
            throw new RisorsaNonTrovataException("Non è stato trovato nessun libro con questo id: " + id);
        }
        libroRepository.deleteById(id);
        return "Libro eliminato con successo";
    }

    private void gestoreValidazioni(LibroDTO libroDTO) throws ErroreValidazioneException {
        if(libroDTO.getTitolo() == null) {
            throw new ErroreValidazioneException("Il titolo inserito non è valido");
        }

        if(libroDTO.getAutore() == null) {
            throw new ErroreValidazioneException("L'autore inserito non è valido");
        }

        if(libroDTO.getIsbn() == null) {
            throw new ErroreValidazioneException("L isbn inserito non è valido");
        }

        if(libroDTO.getCategoria() == null) {
            throw new ErroreValidazioneException("La categoria inserita non è valida");
        }

        if(libroDTO.getAnnoPubblicazione() == null) {
            throw new ErroreValidazioneException("L'anno di pubblicazione non è valida");
        }
        if(libroDTO.getPrezzo() == null) {
            throw new ErroreValidazioneException("Il prezzo inserito non è valido");
        }
    }

}
