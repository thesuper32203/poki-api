package com.example.peerai.pokeapi.entity;

import jakarta.persistence.*;

@Entity(name = "pokemon_names")
public class PokemonEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column (nullable=false)
    private String name;

}
