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

    public static void main(String[] args) {

        Fahrzeug f1 = new Pkw();
        Fahrzeug f2 = new Lkw();
        Pkw p1 = new Pkw();
        Lkw l1 = new Lkw();

        try {
            f1.starten();
            f1.fahren();
            f1.tanken();
            f1.parken();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
        catch (Exception e) {
            e.printStackTrace();
        }

        f1.bremsen();

        System.out.println("-------------------");

        try {
            p1.parken();
        }
        catch (IOException e) {
            e.printStackTrace();
        }

        p1.starten();
        p1.fahren();
        p1.tanken();
        p1.bremsen();

        System.out.println("-------------------");

        try {
            l1.parken();
            l1.starten();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
        catch (Exception e) {
            e.printStackTrace();
        }

        l1.fahren();
        l1.tanken();
        l1.bremsen();

        System.out.println("-------------------");

        //f1.tanken(50); // Die Referenz Fahrzeug kennt diese Methode nicht
        p1.tanken(50); // Ok

        // Referenztyp: links
        // Objekttyp: rechts
        // Statische Methoden und Variablen werden auf dem Referenztyp ausgeführt
        // Instanz-Methoden werden auf dem Objekttyp ausgeführt

    }
}

abstract class Fahrzeug {

    protected abstract void starten() throws IOException;
    public abstract int fahren() throws Exception;
    abstract void bremsen();
    abstract double tanken() throws IOException;
    public abstract void parken() throws Exception;

}

class Pkw extends Fahrzeug {

    @Override
    public void starten() {

    }

    @Override
    public int fahren() {
        return 0;
    }

    @Override
    public void bremsen() throws RuntimeException {

    }

    public void bremsen(int kmh)  { // Überladen

    }

    @Override
    public double tanken() {
        return 0;
    }

    public double tanken(int liter) {
        return 0;
    }

    @Override
    public void parken() throws IOException {

    }
}

class Lkw extends Fahrzeug {


    @Override
    protected void starten() throws IOException {

    }

    @Override
    public int fahren() throws RuntimeException {
        return 0;
    }

    @Override
    protected void bremsen() {

    }

    @Override
    protected double tanken() {
        return 0;
    }

    @Override
    public void parken() throws Exception {

    }
}