package com.javanauta.biblioteca_api.service;

import com.javanauta.biblioteca_api.dto.AutorDTO;
import com.javanauta.biblioteca_api.entity.Autor;
import com.javanauta.biblioteca_api.exception.BusinessException;
import com.javanauta.biblioteca_api.repository.AutorRepository;
import com.javanauta.biblioteca_api.validation.CPFValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AutorService {

    private final AutorRepository repository;

    //POST
    public Autor salvar(AutorDTO dto) {

        validarAutor(dto);

        Autor autor = Autor.builder()
                .nome(dto.getNome())
                .sexo(dto.getSexo())
                .email(dto.getEmail())
                .dataNascimento(dto.getDataNascimento())
                .paisOrigem(dto.getPaisOrigem())
                .cpf(dto.getCpf())
                .build();

        return repository.save(autor);
    }

    //GET
    public List<Autor> listar() {
        return repository.findAll();
    }

    //GET ID
    public Autor buscarPorId(Long id) {

        return repository.findById(id).orElseThrow(() ->
                        new BusinessException("Autor não encontrado"));
    }

    //DELETE
    public void deletar(Long id) {

        if (!repository.existsById(id)) {
            throw new BusinessException("Autor não encontrado");
        }

        repository.deleteById(id);
    }

    //PUT
    public Autor atualizar(Long id, AutorDTO dto) {

        Autor autor = repository.findById(id)
                .orElseThrow(() ->
                        new BusinessException(
                                "Autor não encontrado"
                        )
                );

        validarAutorAtualizacao(id, dto);

        autor.setNome(dto.getNome());
        autor.setSexo(dto.getSexo());
        autor.setEmail(dto.getEmail());
        autor.setDataNascimento(dto.getDataNascimento());
        autor.setPaisOrigem(dto.getPaisOrigem());
        autor.setCpf(dto.getCpf());

        return repository.save(autor);
    }


    //VALIDAR POST
    private void validarAutor(AutorDTO dto) {

        // REGRA CPF OBRIGATÓRIO PARA BRASIL
        if (dto.getPaisOrigem() != null &&
                dto.getPaisOrigem().equalsIgnoreCase("Brasil") ||
                dto.getPaisOrigem().equalsIgnoreCase("Brazil")) {

            if (dto.getCpf() == null ||
                    dto.getCpf().isBlank()) {

                throw new BusinessException(
                        "CPF é obrigatório para autores brasileiros"
                );
            }

            if (!CPFValidator.isValid(dto.getCpf())) {

                throw new BusinessException(
                        "CPF inválido"
                );
            }
        }

        // DATA FUTURA
        if (dto.getDataNascimento() != null &&
                dto.getDataNascimento().isAfter(LocalDate.now())) {

            throw new BusinessException(
                    "Data de nascimento inválida"
            );
        }

        // EMAIL DUPLICADO
        if (repository.existsByEmail(dto.getEmail())) {

            throw new BusinessException(
                    "Email já cadastrado"
            );
        }

        // CPF DUPLICADO
        if (dto.getCpf() != null &&
                repository.existsByCpf(dto.getCpf())) {

            throw new BusinessException(
                    "CPF já cadastrado"
            );
        }
    }

    //VALIDAR PUT
    private void validarAutorAtualizacao(
            Long id,
            AutorDTO dto
    ) {

        if ("Brasil".equalsIgnoreCase(dto.getPaisOrigem())) {

            if (dto.getCpf() == null ||
                    dto.getCpf().isBlank()) {

                throw new BusinessException(
                        "CPF é obrigatório para autores brasileiros"
                );
            }
        }

        if (repository.existsByEmailAndIdNot(
                dto.getEmail(),
                id
        )) {

            throw new BusinessException(
                    "Email já cadastrado"
            );
        }

        if (dto.getCpf() != null &&
                repository.existsByCpfAndIdNot(
                        dto.getCpf(),
                        id
                )) {

            throw new BusinessException(
                    "CPF já cadastrado"
            );
        }
    }
}
