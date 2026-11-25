package de.lubowiecki;

public class InterfaceTest {

    public static void main(String[] args) {

        Abc.doSomethingElse(); // Werden direkt auf dem Interface ausgeführt

        Cde c = new Cde();
        c.doSomething();
        c.doSomethingElse2();

        // Anonyme Klasse - Muss alle abstrakten Methoden implementieren
        // Die anonyme Klasse erbt vom Abc-Interface und wird sofort instanziert
        Abc a = new Abc() {
            @Override
            public void doSomething() {
                System.out.println("doSomething aus der anonymen Klasse");
            }
        };

        a.doSomething();

    }
}

interface Abc {

    // Alles (Methoden und Eigenschaften) in einem Interface ist public
    // Alle Eigenschaften sind static final

    void doSomething(); // Abstrakte Methode - Muss implementiert werden


    // Muss NICHT implementiert werden - Werden NICHT vererbt
    static void doSomethingElse() { // Haben einen Body
        System.out.println("static...");
    }

    // Nicht abstrakte Methoden in Interfaces MÜSSEN default sein
    default void doSomethingElse2() {
        System.out.println("doSomethingElse2");
    }

    // Methoden aus Object (equals, hashCode, toString etc.) dürfen nicht
    // als default-Methoden in ein Interface eingebaut werden

    // Interfaces vererben KEINE statischen Methoden
}

class Cde implements Abc {

    @Override
    public void doSomething() {
        System.out.println("doSomething");
    }
}