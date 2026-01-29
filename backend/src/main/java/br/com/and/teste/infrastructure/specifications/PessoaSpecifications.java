package br.com.and.teste.infrastructure.specifications;

import br.com.and.teste.application.dto.PessoaFiltroDto;
import br.com.and.teste.domain.entities.PessoaEntity;
import org.springframework.data.jpa.domain.Specification;

public final class PessoaSpecifications {

    private PessoaSpecifications() {
    }

    public static Specification<PessoaEntity> byFilter(PessoaFiltroDto filtro) {
        if (filtro == null) return null;

        Specification<PessoaEntity> spec = (root, query, cb) -> cb.conjunction();

        if (filtro.getId() != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("id"), filtro.getId()));
        }
        if (filtro.getNome() != null && !filtro.getNome().isBlank()) {
            String like = "%" + filtro.getNome().trim().toLowerCase() + "%";
            spec = spec.and((root, query, cb) -> cb.like(cb.lower(root.get("nome")), like));
        }
        if (filtro.getDataNascimento() != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("dataNascimento"), filtro.getDataNascimento()));
        }
        if (filtro.getCpf() != null && !filtro.getCpf().isBlank()) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("cpf"), filtro.getCpf().trim()));
        }
        if (filtro.getSexo() != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("sexo"), filtro.getSexo()));
        }
        if (filtro.getAltura() != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("altura"), filtro.getAltura()));
        }
        if (filtro.getPeso() != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("peso"), filtro.getPeso()));
        }

        return spec;
    }
}
