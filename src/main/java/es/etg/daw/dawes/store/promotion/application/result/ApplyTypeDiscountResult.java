package es.etg.daw.dawes.store.promotion.application.result;

import es.etg.daw.dawes.store.pokemon.infraestructure.web.rest.dto.PokemonResponse;
import java.util.List;

public record ApplyTypeDiscountResult(List<PokemonResponse> actualizados,List<FailedUpdate> fallidos) {

    }
