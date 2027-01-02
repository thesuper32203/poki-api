package com.example.peerai.pokeapi.repository;

import com.example.peerai.pokeapi.entity.PokemonEntity;
import com.example.peerai.pokeapi.model.PokemonModel;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PokemonRepository extends CrudRepository<PokemonEntity, Integer> {

    Optional<PokemonEntity> findByName(String name);

}
