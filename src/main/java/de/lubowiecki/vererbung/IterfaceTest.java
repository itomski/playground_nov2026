package de.lubowiecki.vererbung;

public class IterfaceTest {

    static void main() {

        Printable.getInfo();
        System.out.println(Printable.zahl);

    }
}

// Definieren eine Anforderung, die durch die Implementierung erfüllt werden MUSS
interface Printable {

    int zahl = 10; // automatisch PUBLIC STATIC FINAL - Wird vererbt

    // Alle Methode im Interface sind PUBLIC
    // Abstrakte Instanzmethode
    void print(); // Die Implemetierung kann unterschiedlich ausfallen

    // sind auch public, Müssen ausprogrammiert sein und werde NICHT vererbt
    static void getInfo() {
        System.out.println("Printable: getInfo: " + zahl);
    }

    // (PUBLIC) Instanzmethoden. Müssen ausprogrammiert sein. Werden vererbt. MÜSSEN NICHT implementiert werden
    default void defaultPrint(String text) {
        System.out.println("Default Print: " + text);
    }
}

// Die Methode des Interface MÜSSEN eingebaut werden
class A4Blatt implements Printable {


    @Override
    public void print() { // MUSS implementiert werden
        System.out.println(zahl); // Zugriff auf statische Eigenschaften des Interface möglich
        // getInfo(); // Error: Statische Methode wird NICHT vererbt
    }

    // printDefault KANN ersetzt werden - MUSS aber nicht
}

// T ist ein Platzhalter für einen Klassen-Typ
interface Changeable<T> {

    T change(T input);

}

// Bei der Implementierung wird ein konkreter Typ eingegeben
class Text implements Changeable<String> {

    @Override
    public String change(String input) {
        return input.toUpperCase().substring(3);
    }
}

class Zahl implements Changeable<Double>, Printable {

    // Die Klasse MUSS die abstarkte Methoden aller Interfaces, die es implementiert eibauen

    @Override
    public Double change(Double input) {
        return input * 2;
    }

    @Override
    public void print() {
        //...
    }
}