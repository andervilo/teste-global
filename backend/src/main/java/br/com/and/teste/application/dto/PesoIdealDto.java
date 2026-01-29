package br.com.and.teste.application.dto;

import br.com.and.teste.domain.enums.Sexo;

import java.math.BigDecimal;

public record PesoIdealDto(
        Long id,
        Sexo sexo,
        BigDecimal altura,
        BigDecimal pesoIdeal
) {
}
