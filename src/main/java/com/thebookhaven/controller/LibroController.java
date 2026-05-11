package com.thebookhaven.controller;

import com.thebookhaven.dto.LibroDTO;
import com.thebookhaven.model.Libro;
import jakarta.validation.Valid;
import com.thebookhaven.service.LibroService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/libri")
public class LibroController {

    private final LibroService libroService;

    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/aggiungi")
    public Libro aggiungiLibro(@Valid @RequestBody LibroDTO libroDto) {
        return libroService.addLibro(libroDto.getTitolo(), libroDto.getIsbn(), libroDto.getAutoreId());
    }

    @GetMapping("/tutti")
    public List<Libro> getAllLibri() {
        return libroService.getAllLibri();
    }

    @GetMapping("/cerca")
    public List<Libro> cercaPerTitolo(@RequestParam String titolo) {
        return libroService.findByTitolo(titolo);
    }

}
