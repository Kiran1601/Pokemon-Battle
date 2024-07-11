package com.impact.pokemon;

public class Pokemon {
    private String name;
    private String type;
    private int attack;
    private int defense;
    private int speed;
    private int hp;

    public Pokemon(String name, String type, int attack, int defense, int speed, int hp) {
        this.name = name;
        this.type = type;
        this.attack = attack;
        this.defense = defense;
        this.speed = speed;
        this.hp = hp;
    }

    // Getters and Setters

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public int getAttack() {
        return attack;
    }

    public int getDefense() {
        return defense;
    }

    public int getSpeed() {
        return speed;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public double getEffectivenessModifier(Pokemon defender) {
        switch (this.type) {
            case "Fire":
                return defender.type.equals("Grass") ? 2.0 :
                        defender.type.equals("Water") ? 0.5 : 1.0;
            case "Water":
                return defender.type.equals("Fire") ? 2.0 :
                        defender.type.equals("Electric") ? 0.5 : 1.0;
            case "Grass":
                return defender.type.equals("Electric") ? 2.0 :
                        defender.type.equals("Fire") ? 0.5 : 1.0;
            case "Electric":
                return defender.type.equals("Water") ? 2.0 :
                        defender.type.equals("Grass") ? 0.5 : 1.0;
            default:
                return 1.0;
        }
    }
}
