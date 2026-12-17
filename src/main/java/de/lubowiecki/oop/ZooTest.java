package de.lubowiecki.oop;

import java.util.ArrayList;
import java.util.List;

public class ZooTest {

    public static void main(String[] args) {

        List<Laut> zoo = new ArrayList<>();
        zoo.add(new Affe());
        zoo.add(new Zebra());
        zoo.add(new Loewe());
        zoo.add(new Igel());

        for(Laut l : zoo) {
            // Refernztyp sagt, welche Methoden verwendet werden dürfen
            // Objekttyp sagt, was bei der Ausführung der Methoden passiert
            l.gibLaut(); // Das Interface stellt sicher, dass alles in der Liste die Methode "gibLaut" hat
        }
    }
}

// Interface beschreibt die öffentliche Schnittstelle
// Interfaces sind vorzuziehen, wenn die Methoden sehr unterschiedlich implementiert werden müssen und
// eventuell noch weitere Interfaces oder Klassen erweitert werden
// Stell sicher, dass jede abgeleitete Klasse bestimmte Methoden enthält (Vertrag)
interface Laut {
    void gibLaut();
}

class Affe implements Laut {

    @Override
    public void gibLaut() {
        System.out.println("Ugh ugh ugh!");
    }
}

class Zebra implements Laut {

    @Override
    public void gibLaut() {
        System.out.println("Wirrr wirrr!");
    }
}

class Loewe implements Laut {

    @Override
    public void gibLaut() {
        System.out.println("GRRRRRRRR!");
    }
}

class Igel implements Laut {

    @Override
    public void gibLaut() {
        System.out.println("...");
    }
}
