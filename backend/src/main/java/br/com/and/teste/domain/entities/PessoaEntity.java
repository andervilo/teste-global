package br.com.and.teste.domain.entities;

import br.com.and.teste.domain.enums.Sexo;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "pessoa", uniqueConstraints = {
        @UniqueConstraint(name = "uk_pessoa_cpf", columnNames = "cpf")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PessoaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String nome;

    @Column(name = "data_nasc", nullable = false)
    private LocalDate dataNascimento;

    @Column(nullable = false, length = 14)
    private String cpf;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 1)
    private Sexo sexo;

    @Column(nullable = false, precision = 6, scale = 3) // ex: 1.750
    private BigDecimal altura;

    @Column(nullable = false, precision = 7, scale = 3) // ex: 85.500
    private BigDecimal peso;
}

