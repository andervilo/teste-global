package br.com.and.teste.rest;

import br.com.and.teste.application.dto.PessoaDto;
import br.com.and.teste.application.usecases.EditarPessoaUsecase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pessoas")
@RequiredArgsConstructor
@Tag(name = "Pessoas")
public class EditarPessoaController extends BaseController {

    private final EditarPessoaUsecase editarPessoaUsecase;

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza dados de uma pessoa")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Pessoa atualizada",
                    content = @Content(schema = @Schema(implementation = PessoaDto.class))),
            @ApiResponse(responseCode = "404", description = "Pessoa não encontrada", content = @Content)
    })
    public ResponseEntity<PessoaDto> editar(@PathVariable Long id, @RequestBody PessoaDto dto) {
        PessoaDto updated = editarPessoaUsecase.execute(id, dto);
        return ok(updated);
    }
}
