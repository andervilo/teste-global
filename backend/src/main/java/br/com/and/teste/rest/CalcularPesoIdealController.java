package br.com.and.teste.rest;

import br.com.and.teste.application.dto.PesoIdealDto;
import br.com.and.teste.application.usecases.CalcularPesoIdealUsecase;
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
@Tag(name = "Cálculos")
public class CalcularPesoIdealController extends BaseController {

    private final CalcularPesoIdealUsecase calcularPesoIdealUsecase;

    @GetMapping("/{id}/peso-ideal")
    @Operation(summary = "Calcula o peso ideal para a pessoa informada")
    @ApiResponse(responseCode = "200", description = "Peso ideal calculado",
            content = @Content(schema = @Schema(implementation = PesoIdealDto.class)))
    public ResponseEntity<PesoIdealDto> calcular(@PathVariable Long id) {
        return ok(calcularPesoIdealUsecase.execute(id));
    }
}
