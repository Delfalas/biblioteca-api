package com.javanauta.biblioteca_api.controller;

import com.javanauta.biblioteca_api.dto.AutorDTO;
import com.javanauta.biblioteca_api.entity.Autor;
import com.javanauta.biblioteca_api.service.AutorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/autores")
@RequiredArgsConstructor
public class AutorController {

    private final AutorService service;

    @PostMapping
    public Autor salvar(@RequestBody @Valid AutorDTO dto) {
        return service.salvar(dto);
    }

    @GetMapping
    public List<Autor> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Autor buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public Autor atualizar(@PathVariable Long id, @RequestBody @Valid AutorDTO dto) {
        return service.atualizar(id, dto);
    }
}
