package com.impact.pokemon;

public class PokemonBattleResult {
    private Pokemon winner;
    private int remainingHp;

    public PokemonBattleResult(Pokemon winner, int remainingHp) {
        this.winner = winner;
        this.remainingHp = remainingHp;
    }

    public Pokemon getWinner() {
        return winner;
    }

    public int getRemainingHp() {
        return remainingHp;
    }
}
