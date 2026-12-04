package de.lubowiecki.aufgaben;

import java.util.Locale;
import java.util.Random;
import java.util.ResourceBundle;
import java.util.Scanner;

public class Aufgabe43 {

    /*
    Schreibe eine Konsolen Anwendung, die mich nach einer Anzahl fragt.
    Danach wird eine passende Anzahl Zufallszahlen erzeugt.
    Am Ende werde ich gerfagt, ob ich es wiederholen will.

    Die Benutzerführung soll in 3 verschiedenen Sprachen möglich sein.
    Verwende dazu ResourceBundles.
    */

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();

        Locale.setDefault(Locale.US); // Muss vor der Erzeugung des Bundles gesetzt werden
        ResourceBundle bundle = ResourceBundle.getBundle("spiel");


        boolean loop = false;

        do {
            System.out.println(bundle.getString("question1"));
            int nr = scanner.nextInt();

            for (int i = 0; i < nr; i++) {
                System.out.println(rand.nextInt(1, 101));
            }

            System.out.println(bundle.getString("question2"));
            String exitStr = scanner.next();

            if(exitStr.equalsIgnoreCase("j") || exitStr.equalsIgnoreCase("y"))
                loop = true;
            else
                loop = false;

        } while(loop);

    }
}