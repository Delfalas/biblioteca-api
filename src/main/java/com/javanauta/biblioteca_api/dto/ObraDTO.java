package com.javanauta.biblioteca_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class ObraDTO {

    @NotBlank
    private String nome;

    @Size(max = 240)
    private String descricao;

    private LocalDate dataPublicacao;

    private LocalDate dataExposicao;

    private List<Long> autoresIds;

}
