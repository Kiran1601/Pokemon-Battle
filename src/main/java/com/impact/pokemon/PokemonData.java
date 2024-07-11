package com.impact.pokemon;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Component
public class PokemonData {

    private final List<Pokemon> pokemons = new ArrayList<>();

    @PostConstruct
    public void init() throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(new ClassPathResource("data/pokemon.csv").getFile()))) {
            String line;
            br.readLine(); // Skip header
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                Pokemon pokemon = new Pokemon(
                        values[1], // Name
                        values[2], // Type
                        Integer.parseInt(values[5]), // Attack
                        Integer.parseInt(values[6]), // Defense
                        Integer.parseInt(values[9]), // Speed
                        Integer.parseInt(values[4])  // HP
                );
                pokemons.add(pokemon);
            }
        } catch (IOException e) {
            // Log the error and rethrow
            throw new IOException("Failed to load Pokemon data from CSV", e);
        }
    }

    public List<Pokemon> getPokemons() {
        return pokemons;
    }

    public Pokemon getPokemonByName(String name) {
        return pokemons.stream().filter(p -> p.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }
}

