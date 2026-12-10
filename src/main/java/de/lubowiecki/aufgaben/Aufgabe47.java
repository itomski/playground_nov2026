package de.lubowiecki.aufgaben;

public class Aufgabe47 {

    /*
    Schreibe eine Klasse Printer mit folgender Methode

        public void print(String)

    1. Überlade die Methode 4 Mal.
        -> Andere Varianten der Methode bereitstellen
            -> Methoden mit gleichem Namen aber anderen Parametern anbieten

    2. Überschreibe die Methode 1 Mal (Erweitere das Programm so, dass ein Überschreiben möglich ist).
        -> Geerbte Methode durch eine Neue ersetzen
            -> Die Signatur MUSS gleich beleiben - auch der Rückgabetyp
     */

    public static void main(String[] args) {

        Printer printer = new Printer();
        printer.print("Hallo");
        printer.print(256);
        printer.print("Moin", 17);

        System.out.println();

        // Referenztyp: Printer
        // Objekttyp: NextPrinter
        Printer printer2 = new NextPrinter();
        printer2.print("Hallo Welt"); // Verwendet die Überschriebene Methode

        System.out.println();

        machDenJob(new Printer(), "Das ist das Haus von Nikigraus");

        System.out.println();

        machDenJob(new NextPrinter(), "Das ist das Haus von Nikigraus");

        System.out.println();

        machDenJob(new VeryNextPrinter(), "Das ist das Haus von Nikigraus");

    }

    static void machDenJob(Printer p, String text) {
        p.print(text); // Polymorphischer Aufruf auf dem Objekttyp
    }
}

class Printer {

    /*
    Überladen(Overloading) = gleicher Methodenname - andere Parameterliste
        Zugriffsmodi KANN anders sein
        Rückgabetyp KANN anders sein
        KANN eine neue/andere Exception werfen
     */

    public void print(String str) {
        System.out.println(str);
    }

    public void print(int zahl) { // Überladen
        System.out.println(zahl);
    }

    public void print(String str, int anzahl) { // Überladen
        for (int i = 0; i < anzahl; i++) {
            System.out.println(i + ": " + str);
        }
    }
}

class NextPrinter extends Printer {

    // Alle nicht-privaten Methoden von Printer werden geerbt

    /*
    Voraussetzung: Eine Erbbeziehung

    Überschreiben (Overriding) = Geerbte Methode in der Kindklasse ersetzen
        -> Methodenname MUSS gleich sein
        -> Parameterliste MUSS gleich sein
        -> Rückgabetyp MUSS gleich oder Kovariant sein
        -> Zugriffsmodi darf nicht einschränkender sein
        -> Darf keine neuen CheckedExceptions werfen

        Das Verhalten (Body) der Original-Methode wird ersetzt
     */

    public void print(String str) { // Überschreiben
        System.out.println("###: " + str.toLowerCase());
    }
}

class VeryNextPrinter extends Printer {

    @Override
    public void print(String str) {
        System.out.println("$$$: " + str.toUpperCase() + " $$$");
    }
}
