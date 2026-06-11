package com.javanauta.biblioteca_api.service;

import com.javanauta.biblioteca_api.dto.AutorDTO;
import com.javanauta.biblioteca_api.entity.Autor;
import com.javanauta.biblioteca_api.exception.BusinessException;
import com.javanauta.biblioteca_api.repository.AutorRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AutorServiceTest {

    @InjectMocks
    private AutorService service;

    @Mock
    private AutorRepository repository;

    @Test
    void deveSalvarAutorComSucesso() {

        AutorDTO dto = new AutorDTO();

        dto.setNome("Machado");
        dto.setEmail("machado@email.com");
        dto.setPaisOrigem("Brasil");
        dto.setCpf("12345678901");
        dto.setDataNascimento(LocalDate.of(1990,1,1));

        when(repository.existsByEmail(anyString()))
                .thenReturn(false);

        when(repository.existsByCpf(anyString()))
                .thenReturn(false);

        Autor autorSalvo = Autor.builder()
                .id(1L)
                .nome(dto.getNome())
                .build();

        when(repository.save(any(Autor.class)))
                .thenReturn(autorSalvo);

        Autor resultado = service.salvar(dto);

        assertNotNull(resultado);
        assertEquals("Machado", resultado.getNome());

        verify(repository, times(1))
                .save(any(Autor.class));
    }

    @Test
    void deveLancarErroQuandoBrasileiroSemCpf() {

        AutorDTO dto = new AutorDTO();

        dto.setNome("Autor");
        dto.setEmail("autor@email.com");
        dto.setPaisOrigem("Brasil");
        dto.setDataNascimento(LocalDate.now());

        BusinessException exception =
                assertThrows(
                        BusinessException.class,
                        () -> service.salvar(dto)
                );

        assertEquals(
                "CPF é obrigatório para autores brasileiros",
                exception.getMessage()
        );
    }

    @Test
    void deveLancarErroQuandoEmailDuplicado() {

        AutorDTO dto = new AutorDTO();

        dto.setNome("Autor");
        dto.setEmail("duplicado@email.com");
        dto.setPaisOrigem("Brasil");
        dto.setCpf("12345678901");
        dto.setDataNascimento(LocalDate.now());

        when(repository.existsByEmail(anyString()))
                .thenReturn(true);

        BusinessException exception =
                assertThrows(
                        BusinessException.class,
                        () -> service.salvar(dto)
                );

        assertEquals(
                "Email já cadastrado",
                exception.getMessage()
        );
    }

    @Test
    void deveBuscarAutorPorId() {

        Autor autor = Autor.builder()
                .id(1L)
                .nome("Machado")
                .build();

        when(repository.findById(1L))
                .thenReturn(Optional.of(autor));

        Autor resultado = service.buscarPorId(1L);

        assertEquals("Machado", resultado.getNome());
    }

    @Test
    void deveLancarErroAoBuscarAutorInexistente() {

        when(repository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                BusinessException.class,
                () -> service.buscarPorId(1L)
        );
    }

    @Test
    void deveAtualizarAutor() {

        Autor autor = Autor.builder()
                .id(1L)
                .nome("Machado")
                .build();

        AutorDTO dto = new AutorDTO();

        dto.setNome("Machado Atualizado");
        dto.setEmail("novo@email.com");
        dto.setPaisOrigem("Brasil");
        dto.setCpf("12345678901");
        dto.setDataNascimento(LocalDate.now());

        when(repository.findById(1L))
                .thenReturn(Optional.of(autor));

        when(repository.existsByEmailAndIdNot(
                anyString(),
                anyLong()))
                .thenReturn(false);

        when(repository.existsByCpfAndIdNot(
                anyString(),
                anyLong()))
                .thenReturn(false);

        when(repository.save(any(Autor.class)))
                .thenReturn(autor);

        Autor resultado =
                service.atualizar(1L, dto);

        verify(repository)
                .save(any(Autor.class));
    }
}