package de.lubowiecki.aufgaben.loesungen.a47;

import java.util.Random;

public class D20Dice extends Dice {

    public int roll() { // Methode aus Dice wurde überschrieben
        Random random = new Random();
        return random.nextInt(1, 21); // Werten von 1 bis inkl. 20
    }
}
