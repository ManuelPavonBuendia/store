package es.etg.daw.dawes.store.promotion.infraestructure.web.rest.controller;

import es.etg.daw.dawes.store.promotion.application.command.ApplyTypeDiscountCommand;
import es.etg.daw.dawes.store.promotion.application.result.ApplyTypeDiscountResult;
import es.etg.daw.dawes.store.promotion.application.service.ApplyTypeDiscountService;
import es.etg.daw.dawes.store.promotion.infraestructure.mapper.PromotionMapper;
import es.etg.daw.dawes.store.promotion.infraestructure.web.rest.dto.PromotionResponse;
import es.etg.daw.dawes.store.promotion.infraestructure.web.rest.dto.TypeDiscountRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/promotions")
@RequiredArgsConstructor
@Tag(
        name = "Pokémon Promotions",
        description = "Endpoints para gestionar campañas promocionales sobre el catálogo de Pokémon"
)
public class PromotionController {

    private final ApplyTypeDiscountService applyTypeDiscountService;
    private final PromotionMapper promotionMapper;

    @Operation(
            summary = "Aplicar descuento por tipo de Pokémon",
            description = "Consulta el catálogo mediante RestClient, rebaja el precio de los Pokémon del tipo indicado y devuelve un resumen con los actualizados y los fallidos."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Campaña procesada; el resumen indica actualizados y fallidos"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    @PostMapping("/type-discount")
    public ResponseEntity<PromotionResponse> applyTypeDiscount(
            @Valid @RequestBody TypeDiscountRequest request) {

        ApplyTypeDiscountCommand comando = promotionMapper.toCommand(request);
        ApplyTypeDiscountResult resultado = applyTypeDiscountService.applyDiscount(comando);

        return ResponseEntity.ok(promotionMapper.toResponse(comando, resultado));
    }
}