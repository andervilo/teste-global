package br.com.and.teste.rest;

import br.com.and.teste.application.dto.PessoaDto;
import br.com.and.teste.application.usecases.BuscarPessoaPorIdUsecase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pessoas")
@RequiredArgsConstructor
@Tag(name = "Pessoas")
public class BuscarPessoaPorIdController extends BaseController {

    private final BuscarPessoaPorIdUsecase buscarPessoaPorIdUsecase;

    @GetMapping("/{id}")
    @Operation(summary = "Busca pessoa por ID")
    @ApiResponse(responseCode = "200", description = "Pessoa encontrada",
            content = @Content(schema = @Schema(implementation = PessoaDto.class)))
    public ResponseEntity<PessoaDto> buscarPorId(@PathVariable Long id) {
        return ok(buscarPessoaPorIdUsecase.execute(id));
    }
}
