package de.lubowiecki.aufgaben.loesungen.a47;

public class App {

    public static void main(String[] args) {

        // DiceCup cup = new DiceCup(new Dice());
        // DiceCup cup = new DiceCup(new D100Dice());
        DiceCup cup = new DiceCup(new D20Dice());
        cup.roll(10);

    }
}
