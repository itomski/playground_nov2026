package de.lubowiecki.aufgaben.loesungen.a47;

public class DiceCup {

    private Dice dice;

    public DiceCup(Dice dice) {
        // dice muss eine Objekt von Dice oder einer Unterklasse von Dice sein
        this.dice = dice;
    }

    public void roll(int nr) {
        for (int i = 0; i < nr; i++) {
            // roll ist entweder die Methode von dice oder eine überschriebene Version aus einer Unterklasse
            System.out.println(dice.roll());
        }
    }
}
