package br.com.and.teste.application.usecases;

import br.com.and.teste.application.dto.PessoaCreateDto;
import br.com.and.teste.application.dto.PessoaDto;
import br.com.and.teste.application.mappers.PessoaMapper;
import br.com.and.teste.infrastructure.repositories.PessoaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CriarPessoaUsecase {

    private final PessoaRepository pessoaRepository;

    public PessoaDto execute(PessoaCreateDto pessoaCreateDto) {
        return PessoaMapper.toDto(pessoaRepository.save(PessoaMapper.toEntity(pessoaCreateDto)));
    }
}
