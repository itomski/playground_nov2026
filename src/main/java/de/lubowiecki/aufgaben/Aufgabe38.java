package de.lubowiecki.aufgaben;

import java.util.List;
import java.util.Random;
import java.util.function.IntSupplier;
import java.util.function.Supplier;
import java.util.stream.IntStream;

public class Aufgabe38 {

    /*
    Produziere 1_000_000 Zufalsszahlen zwischen 1 - 100.
    Filtere sie, so dass nur Werte unter 6 verarbeitet werden.
    Multipliziere jede Zahl mit sich selbst (map).
    Limitiere die Anzahl auf 1000 und sammle sie in einer Liste.
     */

    public static void main(String[] args) {

        Random random = new Random();

        // int getAsInt();
        IntSupplier w100 = () -> random.nextInt(1, 101);

        List<Integer> auswahl = IntStream.generate(w100) // Generiert Zufallszahlen
                .limit(1_000_000) // Hört nach 1.000.000 Zufallszahlen auf
                .filter(w -> w < 6)
                .map(w -> w * w)
                .limit(100)
                .boxed() // Verpackt die primitiven in ihre Wrapper
                .toList();

        System.out.println(auswahl);
        System.out.println(auswahl.size());
    }
}
