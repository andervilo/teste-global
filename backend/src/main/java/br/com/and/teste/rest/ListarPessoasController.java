package br.com.and.teste.rest;

import br.com.and.teste.application.dto.PessoaDto;
import br.com.and.teste.application.dto.PessoaFiltroDto;
import br.com.and.teste.application.usecases.ListarPessoasUsecase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pessoas")
@RequiredArgsConstructor
@Tag(name = "Pessoas")
public class ListarPessoasController extends BaseController {

    private final ListarPessoasUsecase listarPessoasUsecase;

    @GetMapping
    @Operation(summary = "Lista pessoas com filtros opcionais por query string com paginação")
    @ApiResponse(responseCode = "200", description = "Página de pessoas")
    public ResponseEntity<Page<PessoaDto>> listar(@ParameterObject PessoaFiltroDto filtro) {
        return ok(listarPessoasUsecase.execute(filtro));
    }
}
