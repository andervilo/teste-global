package br.com.and.teste.application.dto;

import br.com.and.teste.domain.enums.Sexo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class PessoaFiltroDto {
    private Long id;
    private String nome;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dataNascimento;
    private String cpf;
    private Sexo sexo;
    private BigDecimal altura;
    private BigDecimal peso;

    @Schema(description = "Número da página (0-based). Padrão: 0", example = "0")
    private Integer pagina;

    @Schema(description = "Quantidade de itens por página. Padrão: 20. Máximo: 200", example = "20")
    private Integer quantidade;
}
