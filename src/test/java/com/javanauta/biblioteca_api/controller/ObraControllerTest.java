package com.javanauta.biblioteca_api.controller;

import com.javanauta.biblioteca_api.exception.BusinessException;
import com.javanauta.biblioteca_api.security.CustomUserDetailsService;
import com.javanauta.biblioteca_api.security.JwtAuthenticationFilter;
import com.javanauta.biblioteca_api.service.JwtService;
import com.javanauta.biblioteca_api.service.ObraService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.doThrow;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ObraController.class)
@AutoConfigureMockMvc(addFilters = false)
class ObraControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ObraService service;

    @MockBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @MockBean
    private CustomUserDetailsService customUserDetailsService;

    @MockBean
    private JwtService jwtService;

    @Test
    void deveExecutarGetObras() throws Exception {

        mockMvc.perform(get("/obras"))
                .andExpect(status().isOk());
    }

    @Test
    void deveExecutarGetObraPorId() throws Exception {

        mockMvc.perform(get("/obras/1"))
                .andExpect(status().isOk());
    }

    @Test
    void deveRetornar400QuandoNomeNaoInformado()
            throws Exception {

        String json = """
            {
                "descricao":"Livro"
            }
            """;

        mockMvc.perform(
                        post("/obras")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(json)
                )
                .andExpect(status().isBadRequest());
    }

    @Test
    void deveExecutarPutObra() throws Exception {

        String json = """
        {
            "nome":"Livro Atualizado",
            "descricao":"Nova descrição",
            "dataPublicacao":"2025-01-01",
            "autoresIds":[1]
        }
        """;

        mockMvc.perform(
                        put("/obras/1")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(json)
                )
                .andExpect(status().isOk());
    }

    @Test
    void deveExecutarDeleteObra() throws Exception {

        mockMvc.perform(delete("/obras/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void deveRetornar404QuandoObraNaoExistir() throws Exception {

        doThrow(new BusinessException("Obra não encontrada"))
                .when(service)
                .deletar(999L);

        mockMvc.perform(delete("/obras/999"))
                .andExpect(status().isBadRequest());
    }
}