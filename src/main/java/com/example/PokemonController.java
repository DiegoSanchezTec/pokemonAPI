package com.example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/pokemon") // Changed from "/weather" to "/pokemon"
public class PokemonController {

    private final String POKE_API = "https://pokeapi.co/api/v2";

    @GetMapping("/{namePokemon}")
    public String getPokemon(@PathVariable String namePokemon) { 
        try {
            RestTemplate restTemplate = new RestTemplate();
            
            String url = POKE_API + "/pokemon/" + namePokemon.toLowerCase(); 

            if (namePokemon == null || namePokemon.isEmpty()) {
                return "Error: Pokemon name is required";
            }

            Pokemon pokemon = restTemplate.getForObject(url, Pokemon.class);
 
            if (pokemon != null) {
                // Format the response with the required information
                return String.format(
                    "Nombre: %s%nID: %d%nTipos: %s%nAltura: %d%nUbicaciones_link: %s",
                    pokemon.getName(),
                    pokemon.getId(),
                    pokemon.getTypeNames(),
                    pokemon.getHeight(),
                    pokemon.getLocation_area_encounters()
                );
            }

            return "Error: Pokemon not found";
        
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
    
    // Alternative method that returns JSON response (more RESTful)
    @GetMapping("/json/{namePokemon}")
    public Pokemon getPokemonJson(@PathVariable String namePokemon) {
        try {
            RestTemplate restTemplate = new RestTemplate();
            
            String url = POKE_API + "/pokemon/" + namePokemon.toLowerCase(); 

            if (namePokemon == null || namePokemon.isEmpty()) {
                throw new RuntimeException("Pokemon name is required");
            }

            Pokemon pokemon = restTemplate.getForObject(url, Pokemon.class);
            
            if (pokemon == null) {
                throw new RuntimeException("Pokemon not found: " + namePokemon);
            }
            
            return pokemon;
            
        } catch (Exception e) {
            throw new RuntimeException("Error retrieving Pokemon: " + e.getMessage());
        }
    }
}