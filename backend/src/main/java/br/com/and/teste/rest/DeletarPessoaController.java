package br.com.and.teste.rest;

import br.com.and.teste.application.usecases.DeletarPessoaUsecase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pessoas")
@RequiredArgsConstructor
@Tag(name = "Pessoas")
public class DeletarPessoaController extends BaseController {

    private final DeletarPessoaUsecase deletarPessoaUsecase;

    @DeleteMapping("/{id}")
    @Operation(summary = "Remove uma pessoa por ID")
    @ApiResponse(responseCode = "204", description = "Pessoa removida")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        deletarPessoaUsecase.execute(id);
        return noContent();
    }
}
