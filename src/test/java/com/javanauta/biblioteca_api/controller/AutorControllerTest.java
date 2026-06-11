package com.javanauta.biblioteca_api.controller;

import com.javanauta.biblioteca_api.security.CustomUserDetailsService;
import com.javanauta.biblioteca_api.security.JwtAuthenticationFilter;
import com.javanauta.biblioteca_api.service.AutorService;
import com.javanauta.biblioteca_api.service.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(AutorController.class)
@AutoConfigureMockMvc(addFilters = false)
class AutorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AutorService service;

    @MockBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @MockBean
    private CustomUserDetailsService customUserDetailsService;

    @MockBean
    private JwtService jwtService;

    @Test
    void deveRetornar400QuandoDadosInvalidos()
            throws Exception {

        String json = """
        {
            "nome": ""
        }
        """;

        mockMvc.perform(
                        post("/autores")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(json)
                )
                .andExpect(status().isBadRequest());
    }

    @Test
    void deveExecutarPutAutor() throws Exception {

        String json = """
    {
      "nome":"Machado Atualizado",
      "email":"machado@email.com",
      "paisOrigem":"Brasil",
      "cpf":"12345678901",
      "dataNascimento":"1990-01-01"
    }
    """;

        mockMvc.perform(
                        put("/autores/1")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(json)
                )
                .andExpect(status().isOk());
    }

    @Test
    void deveExecutarGetAutores() throws Exception {

        mockMvc.perform(get("/autores"))
                .andExpect(status().isOk());
    }

    @Test
    void deveExecutarGetAutorPorId() throws Exception {

        mockMvc.perform(get("/autores/1"))
                .andExpect(status().isOk());
    }

    @Test
    void deveExecutarDeleteAutor() throws Exception {

        mockMvc.perform(delete("/autores/1"))
                .andExpect(status().isNoContent());
    }
}