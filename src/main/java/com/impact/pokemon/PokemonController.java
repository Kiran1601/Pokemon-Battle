package com.impact.pokemon;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class PokemonController {

    @Autowired
    private PokemonBattleService battleService;

    @Autowired
    private PokemonData pokemonData;

    @GetMapping("/attack")
    public Map<String, Object> attack(@RequestParam String pokemonA, @RequestParam String pokemonB) throws IOException {
        Pokemon p1 = pokemonData.getPokemonByName(pokemonA);
        Pokemon p2 = pokemonData.getPokemonByName(pokemonB);

        if (p1 == null || p2 == null) {
            throw new IllegalArgumentException("Pokemon not found");
        }

        PokemonBattleResult result = battleService.battle(p1, p2);
        Map<String, Object> response = new HashMap<>();
        response.put("winner", result.getWinner().getName());
        response.put("hitPoints", result.getRemainingHp());

        return response;
    }

}