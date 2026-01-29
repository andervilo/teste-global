package br.com.and.teste.application.usecases;

import br.com.and.teste.application.dto.PessoaDto;
import br.com.and.teste.application.mappers.PessoaMapper;
import br.com.and.teste.domain.entities.PessoaEntity;
import br.com.and.teste.infrastructure.exceptions.NotFoundException;
import br.com.and.teste.infrastructure.repositories.PessoaRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EditarPessoaUsecase {
    
    private final PessoaRepository pessoaRepository;
    
    @Transactional
    public PessoaDto execute(Long id, PessoaDto pessoaDto) {
        var pessoaExistente = pessoaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Pessoa não encontrada!"));
        montarUpdate(pessoaDto, pessoaExistente);
        return PessoaMapper.toDto(pessoaRepository.save(pessoaExistente));
    }
    
    private void montarUpdate(PessoaDto pessoaDto, PessoaEntity pessoaExistente){        
        if (pessoaDto.nome() != null) pessoaExistente.setNome(pessoaDto.nome());
        if (pessoaDto.dataNascimento() != null) pessoaExistente.setDataNascimento(pessoaDto.dataNascimento());
        if (pessoaDto.cpf() != null) pessoaExistente.setCpf(pessoaDto.cpf());
        if (pessoaDto.sexo() != null) pessoaExistente.setSexo(pessoaDto.sexo());
        if (pessoaDto.altura() != null) pessoaExistente.setAltura(pessoaDto.altura());
        if (pessoaDto.peso() != null) pessoaExistente.setPeso(pessoaDto.peso());        
    }
}
