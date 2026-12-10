package de.lubowiecki.aufgaben;

import java.time.LocalDate;
import java.time.temporal.ChronoField;
import java.time.temporal.ChronoUnit;

public class Aufgabe48 {

    /*
    Schaut euch bitte die ENUMs
    ChronoUnit und ChronoField an.
    Was ist der Unterschied?

    Schreibe je 2 Beispiele für die Verwendung.
     */

    public static void main(String[] args) {

        // ChronoUnit: Einheiten
        LocalDate ld = LocalDate.now();
        ld = ld.plus(100, ChronoUnit.DAYS); // plus 100 Tage

        // UnsupportedTemporalTypeException
        // ld = ld.plus(3, ChronoUnit.HALF_DAYS); // plus 3 halbe Tage

        System.out.println(ld.isSupported(ChronoUnit.HALF_DAYS)); // Im Datum gibt es keine Zeitangabe
        System.out.println(ld.isSupported(ChronoUnit.MONTHS));

        // ChronoField: Bestimmte Angabe
        int tagDesMonats = ld.get(ChronoField.DAY_OF_MONTH); // Abfrage einer bestimmten Position (Tag des Monats)
        System.out.println(tagDesMonats);

        int jahr = ld.get(ChronoField.YEAR_OF_ERA);
        System.out.println(jahr);

        // UnsupportedTemporalTypeException
        int minuten = ld.get(ChronoField.MINUTE_OF_DAY); // Datum hat keine Minutenangabe
        System.out.println(minuten);
    }
}
