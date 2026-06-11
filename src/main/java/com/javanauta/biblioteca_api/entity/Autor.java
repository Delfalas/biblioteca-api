package com.javanauta.biblioteca_api.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String sexo;

    @Column(unique = true)
    private String email;

    private LocalDate dataNascimento;

    private String paisOrigem;

    @Column(unique = true)
    private String cpf;

    @ManyToMany(mappedBy = "autores")
    @JsonIgnore
    private List<Obra> obras;

}
