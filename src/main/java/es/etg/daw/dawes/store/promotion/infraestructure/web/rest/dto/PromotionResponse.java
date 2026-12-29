package es.etg.daw.dawes.store.promotion.infraestructure.web.rest.dto;

import es.etg.daw.dawes.store.pokemon.infraestructure.web.rest.dto.PokemonResponse;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

@Schema(name = "PromotionResponse",
        description = "Resumen de una campaña de descuento por tipo de Pokémon")
public record PromotionResponse(
        @Schema(description = "Tipo al que se aplicó la campaña", example = "Eléctrico")
        String tipo,

        @Schema(description = "Porcentaje de descuento aplicado", example = "15.0")
        double descuento,

        @Schema(description = "Número de Pokémon actualizados", example = "2")
        int totalActualizados,

        @Schema(description = "Número de Pokémon que no se pudieron actualizar", example = "0")
        int totalFallidos,

        @Schema(description = "Pokémon actualizados correctamente")
        List<PokemonResponse> actualizados,

        @Schema(description = "Pokémon que fallaron, con el motivo")
        List<Fallo> fallidos) {

    @Schema(name = "PromotionFallo", description = "Pokémon cuya actualización falló")
    public record Fallo(int id, String nombre, String motivo) {}
}