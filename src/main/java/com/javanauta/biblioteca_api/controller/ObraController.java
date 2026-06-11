package com.javanauta.biblioteca_api.controller;

import com.javanauta.biblioteca_api.dto.ObraDTO;
import com.javanauta.biblioteca_api.entity.Obra;
import com.javanauta.biblioteca_api.service.ObraService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/obras")
@RequiredArgsConstructor
public class ObraController {

    private final ObraService service;

    @PostMapping
    public Obra salvar(@RequestBody @Valid ObraDTO dto) {
        return service.salvar(dto);
    }

    @GetMapping
    public List<Obra> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Obra buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public Obra atualizar(@PathVariable Long id, @RequestBody @Valid ObraDTO dto) {
        return service.atualizar(id, dto);
    }
}
