package es.etg.daw.dawes.store.pokemon.application.usecase;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import es.etg.daw.dawes.store.pokemon.application.command.CreatePokemonCommand;
import es.etg.daw.dawes.store.pokemon.application.service.CreatePokemonService;
import es.etg.daw.dawes.store.pokemon.domain.model.Pokemon;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;

import static org.mockito.Mockito.verify;
import static org.junit.jupiter.api.Assertions.assertSame;

@ExtendWith(MockitoExtension.class)
class CreatePokemonServiceTest {

    @Mock
    private CreatePokemonUseCase createPokemonUseCase;

    @InjectMocks
    private CreatePokemonService createPokemonService;

    @Test
    void createPokemon_shouldDelegateToUseCase() {
        CreatePokemonCommand comando = new CreatePokemonCommand("Eevee", "Normal", "eevee.png", 15.0);
        Pokemon esperado = new Pokemon(1, "Eevee", "Normal", "eevee.png", 15.0, LocalDateTime.now());
        when(createPokemonUseCase.create(comando)).thenReturn(esperado);

        Pokemon resultado = createPokemonService.createPokemon(comando);

        assertSame(esperado, resultado);
        verify(createPokemonUseCase).create(comando);
    }
}