package br.com.and.teste.rest;

import br.com.and.teste.application.dto.PessoaCreateDto;
import br.com.and.teste.application.dto.PessoaDto;
import br.com.and.teste.application.usecases.CriarPessoaUsecase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pessoas")
@RequiredArgsConstructor
@Tag(name = "Pessoas")
public class CriarPessoaController extends BaseController {

    private final CriarPessoaUsecase criarPessoaUsecase;

    @PostMapping
    @Operation(summary = "Cria uma nova pessoa")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Pessoa criada",
                    content = @Content(schema = @Schema(implementation = PessoaDto.class))),
            @ApiResponse(responseCode = "400", description = "Erro de validação", content = @Content)
    })
    public ResponseEntity<PessoaDto> criar(@RequestBody PessoaCreateDto dto) {
        PessoaDto created = criarPessoaUsecase.execute(dto);
        return created(created.id(), created);
    }
}
