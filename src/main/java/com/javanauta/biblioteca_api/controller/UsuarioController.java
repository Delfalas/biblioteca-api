package com.javanauta.biblioteca_api.controller;

import com.javanauta.biblioteca_api.dto.UsuarioDTO;
import com.javanauta.biblioteca_api.entity.Usuario;
import com.javanauta.biblioteca_api.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService service;

    @PostMapping
    public Usuario salvar(
            @RequestBody UsuarioDTO dto) {

        return service.salvar(dto);
    }

    @GetMapping
    public List<Usuario> listarTodos() {

        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Usuario buscarPorId(
            @PathVariable Long id) {

        return service.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(
            @PathVariable Long id) {

        service.deletar(id);
    }
}