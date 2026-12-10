package de.lubowiecki.aufgaben.loesungen.a47;

// D100Dice IS-A Dice
//  -> Überall wo ein Dice-Objekt erwartet wird, kann auch ein D100Dice übergeben werden
public class D100Dice extends Dice {

    public int roll() { // Methode aus Dice wurde überschrieben
        return (int)(Math.random() * 100) + 1; // Werten von 1 bis inkl. 100
    }
}
