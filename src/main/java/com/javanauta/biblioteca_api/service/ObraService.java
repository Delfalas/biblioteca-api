package com.javanauta.biblioteca_api.service;

import com.javanauta.biblioteca_api.dto.ObraDTO;
import com.javanauta.biblioteca_api.entity.Autor;
import com.javanauta.biblioteca_api.entity.Obra;
import com.javanauta.biblioteca_api.exception.BusinessException;
import com.javanauta.biblioteca_api.repository.AutorRepository;
import com.javanauta.biblioteca_api.repository.ObraRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ObraService {

    private final ObraRepository obraRepository;
    private final AutorRepository autorRepository;

    //PUT
    public Obra salvar(ObraDTO dto) {

        List<Autor> autores =
                autorRepository.findAllById(dto.getAutoresIds());

        Obra obra = Obra.builder()
                .nome(dto.getNome())
                .descricao(dto.getDescricao())
                .dataPublicacao(dto.getDataPublicacao())
                .dataExposicao(dto.getDataExposicao())
                .autores(autores)
                .build();

        if(dto.getDataPublicacao() == null
                && dto.getDataExposicao() == null) {

            throw new BusinessException(
                    "Informe data de publicação ou data de exposição"
            );
        }

        return obraRepository.save(obra);
    }

    //GET
    public List<Obra> listar() {
        return obraRepository.findAll();
    }

    //GET ID
    public Obra buscarPorId(Long id) {
        return obraRepository.findById(id)
                .orElseThrow(
                        () -> new BusinessException(
                                "Obra não encontrada"
                        )
                );
    }

    //DELETE
    public void deletar(Long id) {
        if (!obraRepository.existsById(id)) {
            throw new BusinessException("Obra não encontrada");
        }
        obraRepository.deleteById(id);
    }

    //PUT
    public Obra atualizar(
            Long id,
            ObraDTO dto
    ) {

        Obra obra = obraRepository.findById(id)
                .orElseThrow(() ->
                        new BusinessException(
                                "Obra não encontrada"
                        )
                );

        List<Autor> autores =
                autorRepository.findAllById(
                        dto.getAutoresIds()
                );

        obra.setNome(dto.getNome());
        obra.setDescricao(dto.getDescricao());
        obra.setDataPublicacao(dto.getDataPublicacao());
        obra.setDataExposicao(dto.getDataExposicao());
        obra.setAutores(autores);

        return obraRepository.save(obra);
    }
}
