package com.thebookhaven.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Id primary key e auto-increment
    private Long id;

    private String titolo;
    private String isbn;

    @ManyToOne
    @JoinColumn(name = "autore_id", nullable = false)
    private Autore autore;

}
