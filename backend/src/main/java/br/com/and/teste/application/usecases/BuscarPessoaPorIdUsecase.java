package br.com.and.teste.application.usecases;

import br.com.and.teste.application.dto.PessoaDto;
import br.com.and.teste.application.mappers.PessoaMapper;
import br.com.and.teste.infrastructure.exceptions.NotFoundException;
import br.com.and.teste.infrastructure.repositories.PessoaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BuscarPessoaPorIdUsecase {

    private final PessoaRepository pessoaRepository;

    public PessoaDto execute(Long id) {
        var entity = pessoaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Pessoa não encontrada!"));
        return PessoaMapper.toDto(entity);
    }
}
