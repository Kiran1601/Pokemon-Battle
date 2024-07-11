package com.impact.pokemon;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.boot.web.client.RestTemplateBuilder;

import java.util.Map;

import static java.lang.String.format;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class PokemonControllerTest {

    private final TestRestTemplate rest;

    @Autowired
    private PokemonData pokemonData;

    PokemonControllerTest(@LocalServerPort int port) {
        rest = new TestRestTemplate(new RestTemplateBuilder().rootUri(format("http://localhost:%d", port)));
    }

    @Test
    void testAttackPicksWinnerWithHitPoints() {
        String pokemonA = "Bulbasaur";
        String pokemonB = "Ivysaur";

        Map<String, Object> response = rest.getForObject(format("/attack?pokemonA=%s&pokemonB=%s", pokemonA, pokemonB), Map.class);

        assertEquals(2, response.size());

        String winner = (String) response.get("winner");
        int hitPoints = (int) response.get("hitPoints");

        // Check if the winner is either of the two Pokémon
        assertTrue(pokemonA.equalsIgnoreCase(winner) || pokemonB.equalsIgnoreCase(winner));

        // Ensure hitPoints are a valid positive integer (indicating remaining HP)
        assertTrue(hitPoints > 0);
    }
}
