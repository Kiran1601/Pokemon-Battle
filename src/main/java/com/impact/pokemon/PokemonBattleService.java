package com.impact.pokemon;

import org.springframework.stereotype.Service;

@Service
public class PokemonBattleService {

    public PokemonBattleResult battle(Pokemon pokemon1, Pokemon pokemon2) {
        Pokemon attacker, defender;
        if (pokemon1.getSpeed() > pokemon2.getSpeed() ||
                (pokemon1.getSpeed() == pokemon2.getSpeed() )) {
            attacker = pokemon1;
            defender = pokemon2;
        } else {
            attacker = pokemon2;
            defender = pokemon1;
        }

        while (pokemon1.getHp() > 0 && pokemon2.getHp() > 0) {
            attack(attacker, defender);
            if (defender.getHp() <= 0) {
                return new PokemonBattleResult(attacker, attacker.getHp());
            }
            // Swap attacker and defender
            Pokemon temp = attacker;
            attacker = defender;
            defender = temp;
        }
        return new PokemonBattleResult(defender, defender.getHp());
    }

    private void attack(Pokemon attacker, Pokemon defender) {
        double effectiveness = attacker.getEffectivenessModifier(defender);
        double damage = 50 * ((double) attacker.getAttack() / defender.getDefense()) * effectiveness;
        defender.setHp(defender.getHp() - (int) damage);
    }
}
