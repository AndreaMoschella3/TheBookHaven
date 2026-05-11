package com.thebookhaven.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class LibroControllerTest {

    private static final Pattern ID_PATTERN = Pattern.compile("\"id\":(\\d+)");

    @Autowired
    private MockMvc mockMvc;

    @Test
    void aggiungiLibroConAutoreValidoRestituisceCreated() throws Exception {
        Long autoreId = creaAutore("Elsa Morante", "Italia");

        String libroBody = """
                {
                  "titolo": "La Storia",
                  "isbn": "9788807882394",
                  "autoreId": %d
                }
                """.formatted(autoreId);

        mockMvc.perform(post("/libri/aggiungi")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(libroBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.titolo").value("La Storia"))
                .andExpect(jsonPath("$.isbn").value("9788807882394"))
                .andExpect(jsonPath("$.autore.nome").value("Elsa Morante"));
    }

    @Test
    void aggiungiLibroConAutoreMancanteRestituisceNotFound() throws Exception {
        String libroBody = """
                {
                  "titolo": "Libro inesistente",
                  "isbn": "1234567890",
                  "autoreId": 9999
                }
                """;

        mockMvc.perform(post("/libri/aggiungi")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(libroBody))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errore").exists());
    }

    @Test
    void cercaLibriPerTitoloRestituisceRisultatiCompatibili() throws Exception {
        Long autoreId = creaAutore("Umberto Eco", "Italia");

        String libroBody = """
                {
                  "titolo": "Il nome della rosa",
                  "isbn": "9788845292612",
                  "autoreId": %d
                }
                """.formatted(autoreId);

        mockMvc.perform(post("/libri/aggiungi")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(libroBody))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/libri/cerca")
                        .param("titolo", "rosa"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].titolo").value("Il nome della rosa"));
    }

    private Long creaAutore(String nome, String nazione) throws Exception {
        String autoreBody = """
                {
                  "nome": "%s",
                  "nazione": "%s"
                }
                """.formatted(nome, nazione);

        String responseBody = mockMvc.perform(post("/autori/aggiungi")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(autoreBody))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Matcher matcher = ID_PATTERN.matcher(responseBody);
        assertTrue(matcher.find(), "L'ID dell'autore dovrebbe essere presente nella risposta.");
        return Long.parseLong(matcher.group(1));
    }
}
