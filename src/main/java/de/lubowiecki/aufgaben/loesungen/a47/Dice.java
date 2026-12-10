package de.lubowiecki.aufgaben.loesungen.a47;

public class Dice {

    public int roll() {
        return (int)(Math.random() * 6) + 1; // Werten von 1 bis inkl. 6
    }
}
