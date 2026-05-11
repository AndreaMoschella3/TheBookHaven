package com.thebookhaven.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LibroDTO {

    @NotBlank(message = "Il titolo del libro e obbligatorio.")
    private String titolo;

    private String isbn;

    @NotNull(message = "L'identificativo dell'autore e obbligatorio.")
    private Long autoreId;

}
