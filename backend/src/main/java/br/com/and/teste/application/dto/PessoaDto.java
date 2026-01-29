package br.com.and.teste.application.dto;

import br.com.and.teste.domain.enums.Sexo;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PessoaDto(
        Long id,
        String nome,
        LocalDate dataNascimento,
        String cpf,
        Sexo sexo,
        BigDecimal altura,
        BigDecimal peso
) {
}
