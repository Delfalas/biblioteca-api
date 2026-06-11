package com.javanauta.biblioteca_api.dto;

import com.javanauta.biblioteca_api.entity.Role;
import lombok.Data;

@Data
public class UsuarioDTO {

    private String email;

    private String senha;

    private Role role;
}