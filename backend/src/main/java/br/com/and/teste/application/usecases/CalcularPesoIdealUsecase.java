package br.com.and.teste.application.usecases;

import br.com.and.teste.application.dto.PesoIdealDto;
import br.com.and.teste.domain.entities.PessoaEntity;
import br.com.and.teste.domain.enums.Sexo;
import br.com.and.teste.infrastructure.exceptions.NotFoundException;
import br.com.and.teste.infrastructure.exceptions.ValidationException;
import br.com.and.teste.infrastructure.repositories.PessoaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
@RequiredArgsConstructor
public class CalcularPesoIdealUsecase {

    private static final BigDecimal M_FACTOR = new BigDecimal("72.7");
    private static final BigDecimal M_CONST = new BigDecimal("58");
    private static final BigDecimal F_FACTOR = new BigDecimal("62.1");
    private static final BigDecimal F_CONST = new BigDecimal("44.7");

    private final PessoaRepository pessoaRepository;

    public PesoIdealDto execute(Long id) {
        PessoaEntity pessoa = pessoaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Pessoa não encontrada!"));

        if (pessoa.getSexo() == null) {
            throw new ValidationException("Sexo não informado para a pessoa.");
        }
        if (pessoa.getAltura() == null) {
            throw new ValidationException("Altura não informada para a pessoa.");
        }
        if (pessoa.getAltura().compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValidationException("Altura inválida. Deve ser maior que zero.");
        }

        BigDecimal altura = pessoa.getAltura();
        BigDecimal pesoIdeal;
        if (pessoa.getSexo() == Sexo.M) {
            // (72,7 * altura) - 58
            pesoIdeal = M_FACTOR.multiply(altura).subtract(M_CONST);
        } else {
            // (62,1 * altura) - 44,7
            pesoIdeal = F_FACTOR.multiply(altura).subtract(F_CONST);
        }
        // padroniza escala de 3 casas decimais
        pesoIdeal = pesoIdeal.setScale(3, RoundingMode.HALF_UP);

        return new PesoIdealDto(
                pessoa.getId(),
                pessoa.getSexo(),
                pessoa.getAltura(),
                pesoIdeal
        );
    }
}
