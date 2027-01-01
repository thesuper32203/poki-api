package com.example.peerai.pokeapi.controller;


import com.example.peerai.pokeapi.model.PokemonModel;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.client.RestTestClient;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
public class PokemonControllerTest {

    @Autowired
    RestTestClient restTemplate;

    @Test
    void shouldReturnAPokemonWhenDataIsSaved() {
        restTemplate.get()
                .uri("/pokemon/Pikachu")
                .exchange()
                .expectStatus().isOk();
    }

}
