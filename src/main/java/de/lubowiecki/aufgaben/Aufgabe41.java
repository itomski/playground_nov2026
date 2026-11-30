package de.lubowiecki.aufgaben;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Aufgabe41 {

    /*
    Schreibe eine Liste von Strings.
    Nurtze einen Comparator um die Strings Lexikographisch rückwärts zu sortieren.
    Schreibe einen zweiten Comparator zu Sortierung nach Stringlänge.

    Schreibe eine Liste von Doubles.
    Nurtze einen Comparator um die Zahlen in umgekehrer Reihenfolge zu sortieren

     */

    public static void main(String[] args) {

        List<String> namen = new ArrayList<>();
        namen.addAll(List.of("Scott", "Natasha", "Bob", "Peter", "bob"));

        //Collections.sort(namen); // Natürliche Ordnung
        //Collections.sort(namen, String.CASE_INSENSITIVE_ORDER); // Comparator als Konstante
        //Collections.sort(namen, (v1, v2) -> v2.compareTo(v1)); // Umgekehrte Reihenfolge
        //Collections.sort(namen, String.CASE_INSENSITIVE_ORDER.reversed()); // Umgekehrte Reihenfolge

        Comparator<String> normal = (v1, v2) -> v1.compareTo(v2);
        Collections.sort(namen, normal.reversed());

        Comparator<String> nachLaenge = (v1, v2) -> v1.length() - v2.length();
        //Collections.sort(namen, nachLaenge);
        Collections.sort(namen, nachLaenge.reversed());

        System.out.println(namen);

        System.out.println("------------------");

        List<Double> zahlen = new ArrayList<>();
        zahlen.addAll(List.of(10.15, 22.7, 9.0, -18.2, 2.2));

        //zahlen.sort((z1, z2) -> Double.compare(z1, z2));
        zahlen.sort((z1, z2) -> Double.compare(z2, z1));

        // die compare (Comparator-Interface) Methode beschreibt eine Sortierung und liefert einen int
        // - = kleiner
        // + = größer
        // 0 = gleich

        // die compareTo (Comparable-Interface) Methode beschreibt eine natürliche Ordnung

        System.out.println(zahlen);


    }
}
