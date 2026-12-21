package de.lubowiecki.aufgaben;

import java.io.IOException;

public class Aufgabe55 {

    /*
    Schreibe zwei Klassen, die von Fahrzeug erben und die Methoden überschreiben.
    Definiere zusätzlich 2 überladene Methoden pro Klasse.

    Rufen jeweils die Methoden der neuen Klassen auf.
    Einmal direkt über eine Referenz der Unterlasse.
    Und ein mal über eine Referenz von Fahrzeug.
    */
}

abstract class Fahrzeug {

    protected abstract void starten() throws IOException;
    public abstract int fahren() throws Exception;
    abstract void bremsen();
    abstract double tanken() throws IOException;
    public abstract void parken() throws Exception;

}
