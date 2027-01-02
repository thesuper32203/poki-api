package com.example.peerai.pokeapi.controller;

import com.example.peerai.pokeapi.entity.PokemonEntity;
import com.example.peerai.pokeapi.model.PokemonModel;
import com.example.peerai.pokeapi.repository.PokemonRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/pokemon")
public class PokemonController {


    private final PokemonRepository pokemonRepository;

    public PokemonController(PokemonRepository pokemonRepository) {
        this.pokemonRepository = pokemonRepository;
    }

    @GetMapping("/{name}")
    private ResponseEntity<PokemonModel> findPokemon(@PathVariable String name){

        return pokemonRepository.findByName(name)
                .map(entity -> new PokemonModel(entity.getId(), entity.getName()))
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());

    }

}
