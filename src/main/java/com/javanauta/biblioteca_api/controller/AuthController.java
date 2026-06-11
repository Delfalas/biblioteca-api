package com.javanauta.biblioteca_api.controller;

import com.javanauta.biblioteca_api.dto.LoginDTO;
import com.javanauta.biblioteca_api.dto.TokenDTO;
import com.javanauta.biblioteca_api.entity.Usuario;
import com.javanauta.biblioteca_api.repository.UsuarioRepository;
import com.javanauta.biblioteca_api.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UsuarioRepository repository;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;

    @PostMapping("/login")
    public TokenDTO login(@RequestBody LoginDTO dto) {

        Usuario usuario = repository.findByEmail(dto.getEmail())
                .orElseThrow();

        if (!encoder.matches(dto.getSenha(), usuario.getSenha())) {
            throw new RuntimeException("Senha inválida");
        }

        String token = jwtService.gerarToken(usuario.getEmail());

        return new TokenDTO(token);
    }
}
