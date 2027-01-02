package com.example.peerai.pokeapi.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "pokemon_names")
@Data
public class PokemonEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column (nullable=false)
    private String name;

}
