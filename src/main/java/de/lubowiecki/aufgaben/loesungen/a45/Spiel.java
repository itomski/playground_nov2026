package de.lubowiecki.aufgaben.loesungen.a45;

import java.util.Arrays;
import java.util.Scanner;

public class Spiel {

    private int[] zaehne = new int[32];

    private int anzahlSpieler;

    private int aktuellerSpieler = 1;

    private Scanner scanner = new Scanner(System.in);

    public Spiel() {
        // Alle vorhandenen Zähne setzen
        Arrays.fill(zaehne, 1);

        // Den entzündeten Zahn bestimmen
        int entzuendet = (int)(Math.random() * 32);
        zaehne[entzuendet] = 2;

        System.out.println("Wie viele Spieler?");
        anzahlSpieler = scanner.nextInt();
    }

    public void start() {

        while(true) {
            System.out.println("Spieler: " + aktuellerSpieler);
            zeigeZaehne();
            System.out.println("Welchen Zahn willst du ziehen?");
            int ziehen = scanner.nextInt(); // TODO: Validieren

            if(zaehne[ziehen - 1] == 2) { // Wenn der gewählte Zahn entzündet ist...
                break; // ...Dann: Spiel wird beendet!
            }

            zaehne[ziehen - 1] = -1; // Zahn als gezogen markieren
            System.out.println("Zahn wurde gezogen.");

            aktuellerSpieler++;
            aktuellerSpieler = (aktuellerSpieler > anzahlSpieler) ? aktuellerSpieler % anzahlSpieler : aktuellerSpieler;
        }

        System.out.println("AUUUUAAAAAAAAA!!!!!!");
        System.out.println("Spieler " + aktuellerSpieler + " hat verloren!");
    }

    private void zeigeZaehne() {
        for (int i = 0; i < zaehne.length; i++) {

            String zahn = i + 1 + "";

            if(zaehne[i] == -1)
                zahn = "";

            System.out.printf("%2s ", zahn);
        }
        System.out.println();
    }
}
