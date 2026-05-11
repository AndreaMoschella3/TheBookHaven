package com.thebookhaven.service;

import com.thebookhaven.model.Autore;
import com.thebookhaven.repository.AutoreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutoreService {

    private final AutoreRepository autoreRepository;

    public AutoreService(AutoreRepository autoreRepository){
        this.autoreRepository = autoreRepository;
    }

    public Autore addAutore(String nome, String nazione){

        Autore autore = new Autore();
        autore.setNome(nome);
        autore.setNazione(nazione);

        return autoreRepository.save(autore);
    }

    public List<Autore> getAllAutori() {
        return autoreRepository.findAll();
    }

}
