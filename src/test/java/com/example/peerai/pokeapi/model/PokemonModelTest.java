package com.example.peerai.pokeapi.model;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.JsonTest;
import org.springframework.boot.test.json.JacksonTester;
import org.springframework.boot.test.json.JsonContent;

import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;

@JsonTest
public class PokemonModelTest {

    @Autowired
    JacksonTester<PokemonModel> json;

    @Test
    void pokemonModelTest() throws IOException {

        PokemonModel pokemon = new PokemonModel((long) 1, "Chard");

        JsonContent<PokemonModel> jsonContent = json.write(pokemon);

        assertThat(jsonContent).isStrictlyEqualToJson("pokemon_model.json");
        assertThat(jsonContent).hasJsonPathValue("@.id");
        assertThat(jsonContent).hasJsonPathValue("@.name");
        assertThat(jsonContent).extractingJsonPathNumberValue("@.id")
                .isEqualTo(1);
        assertThat(jsonContent).extractingJsonPathStringValue("@.name")
                .isEqualTo("Chard");

    }
}
