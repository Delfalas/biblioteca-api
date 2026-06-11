package com.javanauta.biblioteca_api.service;

import com.javanauta.biblioteca_api.dto.UsuarioDTO;
import com.javanauta.biblioteca_api.entity.Usuario;
import com.javanauta.biblioteca_api.exception.BusinessException;
import com.javanauta.biblioteca_api.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repository;
    private final PasswordEncoder encoder;

    public Usuario salvar(UsuarioDTO dto) {

        Usuario usuario = Usuario.builder()
                .email(dto.getEmail())
                .senha(encoder.encode(dto.getSenha()))
                .role(dto.getRole())
                .build();

        return repository.save(usuario);
    }

    public List<Usuario> listarTodos() {
        return repository.findAll();
    }

    public Usuario buscarPorId(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new BusinessException("Usuário não encontrado"));
    }

    public void deletar(Long id) {

        if (!repository.existsById(id)) {
            throw new BusinessException("Usuário não encontrado");
        }

        repository.deleteById(id);
    }
}