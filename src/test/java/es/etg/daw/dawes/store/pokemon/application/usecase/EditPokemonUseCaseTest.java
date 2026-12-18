package es.etg.daw.dawes.store.pokemon.application.usecase;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import es.etg.daw.dawes.store.pokemon.application.command.EditPokemonCommand;
import es.etg.daw.dawes.store.pokemon.domain.error.PokemonNotFoundException;
import es.etg.daw.dawes.store.pokemon.domain.model.Pokemon;
import es.etg.daw.dawes.store.pokemon.domain.repository.PokemonRepository;

@ExtendWith(MockitoExtension.class)
class EditPokemonUseCaseTest {

    @Mock
    private PokemonRepository pokemonRepository;

    @Mock
    private FindPokemonByIdUseCase findPokemonByIdUseCase;

    @InjectMocks
    private EditPokemonUseCase editPokemonUseCase;

    @Test
    void update_whenPokemonDoesNotExist_shouldThrowException() {
        // Preparar
        EditPokemonCommand comando = new EditPokemonCommand(99, "nuevo.png", 30.0);
        when(findPokemonByIdUseCase.findById(99)).thenThrow(new PokemonNotFoundException(99));
        // Ejecutar y verificar excepción
        assertThrows(PokemonNotFoundException.class,
                () -> editPokemonUseCase.update(comando));

        // Verificar que NUNCA se intentó guardar
        verify(pokemonRepository, never()).save(any());
    }

    @Test
    void update_whenPokemonExists_shouldUpdatePhotoAndPrice() {
        // Preparar Pokémon existente
        Pokemon existente = new Pokemon(5, "Charmander", "Fuego",
                "charmander.png", 10.0, LocalDateTime.now());
        when(findPokemonByIdUseCase.findById(5)).thenReturn(existente);
        when(pokemonRepository.save(any(Pokemon.class)))
                .thenAnswer(inv -> inv.getArgument(0));

        EditPokemonCommand comando = new EditPokemonCommand(5, "nuevo.png", 20.0);

        // Ejecutar
        Pokemon resultado = editPokemonUseCase.update(comando);

        // Verificar que se mantuvieron nombre y tipo, pero cambiaron foto y precio
        assertEquals("Charmander", resultado.getNombre());
        assertEquals("Fuego", resultado.getTipo());
        assertEquals("nuevo.png", resultado.getFoto());
        assertEquals(20.0, resultado.getPrecio());
    }
}
