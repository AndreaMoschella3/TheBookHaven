package com.thebookhaven.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AutoreDTO {

    @NotBlank(message = "Il nome dell'autore e obbligatorio.")
    private String nome;

    @NotBlank(message = "La nazione dell'autore e obbligatoria.")
    private String nazione;

}
