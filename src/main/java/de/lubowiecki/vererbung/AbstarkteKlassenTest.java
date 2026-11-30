package de.lubowiecki.vererbung;

public class AbstarkteKlassenTest {

    static void main() {

        // AbstractPrinter printer = new AbstractPrinter(); // Error: Kann nicht direkt instanziert werden

        // Referenz darf vom Typ einer Klasse, abstrakten Klasse oder Interface sein
        AbstractPrinter printer = new FarbPrinter(); // Ok
    }
}

// Abstrakte Klassen sind Vorlagen auf denen andere Klassen aufbauen können
// Abstrakte Klassen MÜSSEN mit dem Schlüsselwort abstract markiert werden
abstract class AbstractPrinter {

    // können konkrete und abstrakte Instanzmethoden enthalten
    // können statische Methoden enthalten
    // Methoden und Eigenschaften können verschiedene Access-Modifier haben
    // Eigenschaften können Instanz- oder Klasseneigenschaften sein
    // Eigenschaften können Konstant sein

    // Abstrakte Methoden MÜSSEN mit dem Schlüsselwort abstract markiert werden
    abstract void print();

    // Statische Methoden haben eine Body: Wird vererbt
    static void staticPrint() {
        System.out.println("Static Printer");
    }

    // Konkrete Instanz-Methoden haben eine Body: Wird vererbt
    void instanzPrint(String text) {
        System.out.println("Instanz Printer: " + text);
    }

    // default-Schlüsselwort wird in abstrakten Klassen NICHT verwendet

    // Dürfen auch Konstruktoren haben
    // Wird von der erbenden Klasse verwendet
}

class FarbPrinter extends AbstractPrinter {

    // Abstrakte Methoden MÜSSEN implementiert werden

    @Override
    void print() {
        instanzPrint("Mein Text...");
        staticPrint();
    }

    // Eigenschaften werden gererbt

    // privates Inventar wird NICHT gererbt
}

abstract class GenericPrinter<T> {

    protected T content;

    public GenericPrinter(T content) {
        this.content = content;
    }

    public abstract void print(T input);

}

// Eine Klasse kann mehrere Interface implementieren
// Aber nur EINE Klasse erweitern

class TextPrinter extends GenericPrinter<String> {

    public TextPrinter() {
        super("...content..."); // Muss den Konstruktor der abstrakten Elternklasse mit passendem Typ aufrufen
    }

    @Override
    public void print(String input) {
        System.out.println(content + ", " + input);
    }
}
