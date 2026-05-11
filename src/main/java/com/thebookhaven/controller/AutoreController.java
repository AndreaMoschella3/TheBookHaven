package com.thebookhaven.controller;

import com.thebookhaven.dto.AutoreDTO;
import com.thebookhaven.model.Autore;
import jakarta.validation.Valid;
import com.thebookhaven.service.AutoreService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/autori")
public class AutoreController {

    private final AutoreService autoreService;

    public AutoreController(AutoreService autoreService){
        this.autoreService = autoreService;
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/aggiungi")
    public Autore aggiungiAutore(@Valid @RequestBody AutoreDTO autoreDto) {
        return autoreService.addAutore(autoreDto.getNome(), autoreDto.getNazione());
    }

    @GetMapping("/tutti")
    public List<Autore> getAllAutori() {
        return autoreService.getAllAutori();
    }

}
