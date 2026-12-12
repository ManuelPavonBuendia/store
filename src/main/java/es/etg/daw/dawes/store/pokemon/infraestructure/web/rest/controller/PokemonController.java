package es.etg.daw.dawes.store.pokemon.infraestructure.web.rest.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import es.etg.daw.dawes.store.pokemon.application.command.CreatePokemonCommand;
import es.etg.daw.dawes.store.pokemon.application.command.EditPokemonCommand;
import es.etg.daw.dawes.store.pokemon.application.service.FindPokemonService;
import es.etg.daw.dawes.store.pokemon.application.service.DeletePokemonService;
import es.etg.daw.dawes.store.pokemon.application.service.CreatePokemonService;
import es.etg.daw.dawes.store.pokemon.application.service.EditPokemonService;
import es.etg.daw.dawes.store.pokemon.domain.model.Pokemon;
import es.etg.daw.dawes.store.pokemon.infraestructure.mapper.PokemonMapper;
import es.etg.daw.dawes.store.pokemon.infraestructure.web.rest.dto.PokemonRequest;
import es.etg.daw.dawes.store.pokemon.infraestructure.web.rest.dto.PokemonResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/v1/pokemons")
@RequiredArgsConstructor

@Tag(
        name = "Pokémon Store",
        description = "Endpoints para consultar, registrar, actualizar y eliminar Pokémon en el catálogo de la tienda"
)
public class PokemonController {

  private final CreatePokemonService createPokemonService;
  private final FindPokemonService findPokemonService;
  private final DeletePokemonService deletePokemonService;
  private final EditPokemonService editPokemonService;
  private final PokemonMapper pokemonMapper;

  @Operation(
        summary = "Crear un Pokémon",
        description = "Registra un nuevo Pokémon en el catálogo de la tienda."
  )
  @ApiResponses({
          @ApiResponse(responseCode = "201", description = "Pokémon creado correctamente"),
          @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
  })
  @PostMapping
  public ResponseEntity<PokemonResponse> createPokemon(
      @Valid @RequestBody PokemonRequest request) {

    CreatePokemonCommand comando = pokemonMapper.toCommand(request);
    Pokemon pokemon = createPokemonService.createPokemon(comando);
    PokemonResponse response = pokemonMapper.toResponse(pokemon);

    URI location = ServletUriComponentsBuilder
        .fromCurrentRequest()
        .path("/{id}")
        .buildAndExpand(pokemon.getId())
        .toUri();

    return ResponseEntity.created(location).body(response);
  }
  @Operation(
            summary = "Listar todos los Pokémon",
            description = "Devuelve el listado completo de Pokémon disponibles en la tienda."
  )
  @ApiResponse(responseCode = "200", description = "Listado de Pokémon")
  @GetMapping
  public ResponseEntity<List<PokemonResponse>> allPokemon() {
    List<PokemonResponse> pokemons = findPokemonService.findAll()
        .stream()
        .map(pokemonMapper::toResponse)
        .toList();

    return ResponseEntity.ok(pokemons);
  }

  @Operation(
        summary = "Eliminar un Pokémon",
        description = "Elimina del catálogo el Pokémon identificado por su ID."
  )
  @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Pokémon eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "Pokémon no encontrado")
  })
  @DeleteMapping("/{id}")

  public ResponseEntity<Void> deletePokemon(@PathVariable int id) {
    deletePokemonService.delete(id);
    return ResponseEntity.noContent().build();
  }

  @Operation(
            summary = "Actualizar un Pokémon existente",
            description = "Modifica los datos de un Pokémon identificado por su ID y devuelve su representación actualizada."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Pokémon actualizado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "404", description = "Pokémon no encontrado")
    })
    
  @PutMapping("/{id}")
  public ResponseEntity<PokemonResponse> editPokemon(
      @PathVariable int id,
      @Valid @RequestBody PokemonRequest pokemonRequest) {

    EditPokemonCommand comando = pokemonMapper.toCommand(id, pokemonRequest);
    Pokemon pokemon = editPokemonService.update(comando);
    return ResponseEntity.ok(pokemonMapper.toResponse(pokemon));
  }
}
