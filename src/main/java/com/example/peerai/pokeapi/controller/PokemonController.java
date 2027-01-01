package com.example.peerai.pokeapi.controller;

import com.example.peerai.pokeapi.model.PokemonModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pokemon")
public class PokemonController {

    @GetMapping("/{name}")
    private ResponseEntity<PokemonModel> findPokemon(@PathVariable String name){

        PokemonModel pokemonModel = new PokemonModel(1L, "fail");
        return ResponseEntity.ok(pokemonModel);

    }

}
