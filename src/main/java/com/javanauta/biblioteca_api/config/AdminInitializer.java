package com.javanauta.biblioteca_api.config;

import com.javanauta.biblioteca_api.entity.Role;
import com.javanauta.biblioteca_api.entity.Usuario;
import com.javanauta.biblioteca_api.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class AdminInitializer {

    private final UsuarioRepository repository;
    private final PasswordEncoder encoder;

    @Bean
    CommandLineRunner criarAdmin() {

        return args -> {

            if (repository.findByEmail("admin@admin.com").isEmpty()) {

                Usuario admin = Usuario.builder()
                        .email("admin@admin.com")
                        .senha(encoder.encode("123456"))
                        .role(Role.ROLE_ADMIN)
                        .build();

                repository.save(admin);
            }
        };
    }
}