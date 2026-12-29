package es.etg.daw.dawes.store.promotion.application.usecase;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;

import es.etg.daw.dawes.store.pokemon.infraestructure.web.rest.dto.PokemonRequest;
import es.etg.daw.dawes.store.pokemon.infraestructure.web.rest.dto.PokemonResponse;
import es.etg.daw.dawes.store.promotion.application.command.ApplyTypeDiscountCommand;
import es.etg.daw.dawes.store.promotion.application.result.ApplyTypeDiscountResult;
import es.etg.daw.dawes.store.promotion.domain.repository.PokemonCatalogRepository;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ApplyTypeDiscountUseCaseTest {

    @Mock
    private PokemonCatalogRepository repository;

    @InjectMocks
    private ApplyTypeDiscountUseCase useCase;

    @Test
    void apply_cuandoUnUpdateFalla_informaActualizadosYFallidos() {
        // Arrange
        when(repository.getAll()).thenReturn(List.of(
                new PokemonResponse(1, "A", "Fuego", "fa", 10.0, null),
                new PokemonResponse(2, "B", "Fuego", "fb", 20.0, null),
                new PokemonResponse(3, "C", "Fuego", "fc", 30.0, null)));

        when(repository.update(anyInt(), any(PokemonRequest.class))).thenAnswer(inv -> {
            int id = inv.getArgument(0);
            if (id == 2) {
                throw new IllegalStateException("404 Pokémon no encontrado");
            }
            PokemonRequest r = inv.getArgument(1);
            return new PokemonResponse(id, r.nombre(), r.tipo(), r.foto(), r.precio(), null);
        });

        // Act
        ApplyTypeDiscountResult result = useCase.apply(new ApplyTypeDiscountCommand("fuego", 10.0));

        // Assert
        assertThat(result.actualizados()).extracting(PokemonResponse::id).containsExactly(1, 3);
        assertThat(result.actualizados()).extracting(PokemonResponse::precio).containsExactly(9.0, 27.0);
        assertThat(result.fallidos()).hasSize(1);
        assertThat(result.fallidos().get(0).id()).isEqualTo(2);
        assertThat(result.fallidos().get(0).motivo()).contains("404");
    }
}