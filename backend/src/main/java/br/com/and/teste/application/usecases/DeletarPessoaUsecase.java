package br.com.and.teste.application.usecases;

import br.com.and.teste.infrastructure.exceptions.NotFoundException;
import br.com.and.teste.infrastructure.repositories.PessoaRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeletarPessoaUsecase {

    private final PessoaRepository pessoaRepository;

    @Transactional
    public void execute(Long id) {
        var entity = pessoaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Pessoa não encontrada!"));
        pessoaRepository.delete(entity);
    }
}
