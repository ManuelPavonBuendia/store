package es.etg.daw.dawes.store.pokemon.infraestructure.web.rest.dto;

import java.time.LocalDateTime;
import io.swagger.v3.oas.annotations.media.Schema;
@Schema(
    name = "PokemonResponse",
    description = "Representación de un Pokémon del catálogo de la tienda"
)
public record PokemonResponse(

    @Schema(description = "Identificador único del Pokémon", example = "1")
    int id,

    @Schema(description = "Nombre del Pokémon", example = "Pikachu")
    String nombre,

    @Schema(description = "Tipo elemental o de categoría del Pokémon", example = "Eléctrico")
    String tipo,

    @Schema(
        description = "URL o ruta de la imagen asociada al Pokémon",
        example = "https://cdn.ejemplo.es/pokemons/pikachu.png",
        nullable = true
    )
    String foto,

    @Schema(description = "Precio unitario del Pokémon en la tienda, entre 0 y 100", example = "29.99")
    double precio,

    @Schema(
        description = "Fecha y hora en la que se dio de alta el Pokémon en el catálogo",
        example = "2026-12-12T10:30:00",
        type = "string",
        format = "date-time"
    )
    LocalDateTime createdAt) {
}