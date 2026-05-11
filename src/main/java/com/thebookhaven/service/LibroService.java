package com.thebookhaven.service;

import com.thebookhaven.exception.ResourceNotFoundException;
import com.thebookhaven.model.Autore;
import com.thebookhaven.model.Libro;
import com.thebookhaven.repository.AutoreRepository;
import com.thebookhaven.repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroService {

    private final LibroRepository libroRepository;
    private final AutoreRepository autoreRepository;

    public LibroService(LibroRepository libroRepository, AutoreRepository autoreRepository) {
        this.libroRepository = libroRepository;
        this.autoreRepository = autoreRepository;
    }

    public Libro addLibro(String titolo, String isbn, Long autoreId) {
        Autore autore = autoreRepository.findById(autoreId)
                .orElseThrow(() -> new ResourceNotFoundException("Impossibile creare il libro: l'autore con ID " + autoreId + " non esiste."));

        Libro libro = new Libro();
        libro.setTitolo(titolo);
        libro.setIsbn(isbn);
        libro.setAutore(autore);
        return libroRepository.save(libro);
    }

    public List<Libro> getAllLibri() {
        return libroRepository.findAll();
    }

    public List<Libro> findByTitolo(String titolo) {
        return libroRepository.findByTitoloContainingIgnoreCase(titolo);
    }

}
