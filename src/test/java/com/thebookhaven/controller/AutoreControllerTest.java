package com.thebookhaven.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class AutoreControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void aggiungiAutoreRestituisceCreated() throws Exception {
        String requestBody = """
                {
                  "nome": "Italo Calvino",
                  "nazione": "Italia"
                }
                """;

        mockMvc.perform(post("/autori/aggiungi")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.nome").value("Italo Calvino"))
                .andExpect(jsonPath("$.nazione").value("Italia"));
    }

    @Test
    void aggiungiAutoreInvalidoRestituisceBadRequest() throws Exception {
        String requestBody = """
                {
                  "nome": "",
                  "nazione": ""
                }
                """;

        mockMvc.perform(post("/autori/aggiungi")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.nome").exists())
                .andExpect(jsonPath("$.nazione").exists());
    }
}
