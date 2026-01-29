package br.com.and.teste.application.mappers;

import br.com.and.teste.application.dto.PessoaCreateDto;
import br.com.and.teste.application.dto.PessoaDto;
import br.com.and.teste.domain.entities.PessoaEntity;

import java.util.List;

public class PessoaMapper {

    public static PessoaEntity toEntity(PessoaCreateDto createDto) {
        return PessoaEntity.builder()
                .nome(createDto.nome())
                .dataNascimento(createDto.dataNascimento())
                .cpf(createDto.cpf())
                .sexo(createDto.sexo())
                .peso(createDto.peso())
                .altura(createDto.altura())
                .build();
    }

    public static PessoaEntity toEntity(PessoaDto pessoaDto) {
        return PessoaEntity.builder()
                .nome(pessoaDto.nome())
                .dataNascimento(pessoaDto.dataNascimento())
                .cpf(pessoaDto.cpf())
                .sexo(pessoaDto.sexo())
                .peso(pessoaDto.peso())
                .altura(pessoaDto.altura())
                .build();
    }

    public static PessoaDto toDto(PessoaEntity pessoaEntity) {
        return new PessoaDto(
                pessoaEntity.getId(),
                pessoaEntity.getNome(),
                pessoaEntity.getDataNascimento(),
                pessoaEntity.getCpf(),
                pessoaEntity.getSexo(),
                pessoaEntity.getAltura(),
                pessoaEntity.getPeso()
        );
    }

    public static List<PessoaDto> toDtoList(List<PessoaEntity> pessoaEntities) {
        return pessoaEntities.stream().map(PessoaMapper::toDto).toList();
    }
}
