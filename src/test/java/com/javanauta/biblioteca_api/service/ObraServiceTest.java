package com.javanauta.biblioteca_api.service;

import com.javanauta.biblioteca_api.dto.ObraDTO;
import com.javanauta.biblioteca_api.entity.Autor;
import com.javanauta.biblioteca_api.entity.Obra;
import com.javanauta.biblioteca_api.exception.BusinessException;
import com.javanauta.biblioteca_api.repository.AutorRepository;
import com.javanauta.biblioteca_api.repository.ObraRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ObraServiceTest {

    @InjectMocks
    private ObraService service;

    @Mock
    private ObraRepository obraRepository;

    @Mock
    private AutorRepository autorRepository;

    @Test
    void deveSalvarObraComSucesso() {

        Autor autor = Autor.builder()
                .id(1L)
                .nome("Machado")
                .build();

        ObraDTO dto = new ObraDTO();

        dto.setNome("Dom Casmurro");
        dto.setDescricao("Livro clássico");
        dto.setDataPublicacao(LocalDate.now());
        dto.setAutoresIds(List.of(1L));

        when(autorRepository.findAllById(List.of(1L)))
                .thenReturn(List.of(autor));

        Obra obraSalva = Obra.builder()
                .id(1L)
                .nome("Dom Casmurro")
                .build();

        when(obraRepository.save(any(Obra.class)))
                .thenReturn(obraSalva);

        Obra resultado = service.salvar(dto);

        assertNotNull(resultado);
        assertEquals("Dom Casmurro", resultado.getNome());

        verify(obraRepository, times(1))
                .save(any(Obra.class));
    }

    @Test
    void deveListarObras() {

        List<Obra> obras = List.of(
                Obra.builder()
                        .id(1L)
                        .nome("Livro 1")
                        .build(),
                Obra.builder()
                        .id(2L)
                        .nome("Livro 2")
                        .build()
        );

        when(obraRepository.findAll())
                .thenReturn(obras);

        List<Obra> resultado = service.listar();

        assertEquals(2, resultado.size());
    }

    @Test
    void deveBuscarObraPorId() {

        Obra obra = Obra.builder()
                .id(1L)
                .nome("Livro")
                .build();

        when(obraRepository.findById(1L))
                .thenReturn(Optional.of(obra));

        Obra resultado = service.buscarPorId(1L);

        assertEquals("Livro", resultado.getNome());
    }

    @Test
    void deveLancarErroQuandoObraNaoExiste() {

        when(obraRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                BusinessException.class,
                () -> service.buscarPorId(1L)
        );
    }

    @Test
    void deveAtualizarObra() {

        Obra obra = Obra.builder()
                .id(1L)
                .nome("Livro Antigo")
                .build();

        Autor autor = Autor.builder()
                .id(1L)
                .build();

        ObraDTO dto = new ObraDTO();

        dto.setNome("Livro Atualizado");
        dto.setDescricao("Nova descrição");
        dto.setDataPublicacao(LocalDate.now());
        dto.setAutoresIds(List.of(1L));

        when(obraRepository.findById(1L))
                .thenReturn(Optional.of(obra));

        when(autorRepository.findAllById(List.of(1L)))
                .thenReturn(List.of(autor));

        when(obraRepository.save(any(Obra.class)))
                .thenReturn(obra);

        service.atualizar(1L, dto);

        verify(obraRepository, times(1))
                .save(any(Obra.class));
    }

    @Test
    void deveDeletarObra() {

        when(obraRepository.existsById(1L))
                .thenReturn(true);

        service.deletar(1L);

        verify(obraRepository, times(1))
                .deleteById(1L);
    }

    @Test
    void deveLancarErroAoDeletarObraInexistente() {

        when(obraRepository.existsById(1L))
                .thenReturn(false);

        assertThrows(
                BusinessException.class,
                () -> service.deletar(1L)
        );
    }

    @Test
    void deveLancarErroQuandoNaoInformarDatas() {

        ObraDTO dto = new ObraDTO();

        dto.setNome("Livro");

        assertThrows(
                BusinessException.class,
                () -> service.salvar(dto)
        );
    }
}