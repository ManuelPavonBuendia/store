package es.etg.daw.dawes.store.pokemon.application.usecase;
import es.etg.daw.dawes.store.pokemon.application.command.CreatePokemonCommand;
import es.etg.daw.dawes.store.pokemon.domain.model.Pokemon;
import es.etg.daw.dawes.store.pokemon.domain.repository.PokemonRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreatePokemonUseCaseTest {

    @Mock
    private PokemonRepository pokemonRepository;

    @InjectMocks
    private CreatePokemonUseCase createPokemonUseCase;

    @Test
    void create_shouldSavePokemonWithCommandData() {
        CreatePokemonCommand comando = new CreatePokemonCommand(
                "Pikachu", "Eléctrico", "pikachu.png", 25.50
        );

        when(pokemonRepository.save(any(Pokemon.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Pokemon resultado = createPokemonUseCase.create(comando);

        assertNotNull(resultado);
        assertEquals("Pikachu", resultado.getNombre());
        assertEquals("Eléctrico", resultado.getTipo());
        assertEquals(25.50, resultado.getPrecio());
        assertNotNull(resultado.getCreatedAt());

        ArgumentCaptor<Pokemon> captor = ArgumentCaptor.forClass(Pokemon.class);
        verify(pokemonRepository, times(1)).save(captor.capture());
        Pokemon pokemonGuardado = captor.getValue();
        assertEquals(-1, pokemonGuardado.getId()); 
        assertEquals("Pikachu", pokemonGuardado.getNombre());
    }
}