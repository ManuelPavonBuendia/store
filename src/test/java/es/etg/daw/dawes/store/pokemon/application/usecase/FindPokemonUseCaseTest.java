package es.etg.daw.dawes.store.pokemon.application.usecase;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import es.etg.daw.dawes.store.pokemon.domain.error.PokemonNotFoundException;
import es.etg.daw.dawes.store.pokemon.domain.repository.PokemonRepository;

@ExtendWith(MockitoExtension.class)
class FindPokemonUseCaseTest {

    @Mock
    private PokemonRepository pokemonRepository;

    @InjectMocks
    private FindPokemonUseCase findPokemonUseCase;

    @Test
    void findAll_whenThereAreNoPokemons_shouldThrowException() {
        when(pokemonRepository.getAll()).thenReturn(List.of());

        assertThrows(PokemonNotFoundException.class,
                () -> findPokemonUseCase.findAll());

        verify(pokemonRepository).getAll();
    }
}