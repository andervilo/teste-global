package br.com.and.teste.application.usecases;

import br.com.and.teste.application.dto.PessoaDto;
import br.com.and.teste.application.dto.PessoaFiltroDto;
import br.com.and.teste.application.mappers.PessoaMapper;
import br.com.and.teste.domain.entities.PessoaEntity;
import br.com.and.teste.infrastructure.repositories.PessoaRepository;
import br.com.and.teste.infrastructure.specifications.PessoaSpecifications;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ListarPessoasUsecase {

    private final PessoaRepository pessoaRepository;

    public Page<PessoaDto> execute(PessoaFiltroDto filtro) {
        int pagina = filtro.getPagina() == null || filtro.getPagina() < 0 ? 0 : filtro.getPagina();
        int quantidade = filtro.getQuantidade() == null || filtro.getQuantidade() < 1 ? 20 : Math.min(filtro.getQuantidade(), 200);
        Pageable pageable = PageRequest.of(pagina, quantidade, Sort.by(Sort.Direction.ASC, "id"));

        Specification<PessoaEntity> spec = PessoaSpecifications.byFilter(filtro);
        Page<PessoaEntity> page = (spec == null)
                ? pessoaRepository.findAll(pageable)
                : pessoaRepository.findAll(spec, pageable);

        return page.map(PessoaMapper::toDto);
    }
}
