package de.lubowiecki;

public class MethodenReturn {

    public static void main(String[] args) {

        // AParent p = new AParent(); // AParent ist abstrakt

        // Referenztyp: AParent
        // Objekttyp: AChild
        AParent p = new AChild();
        p.add(10, 15); // Instanz-Methoden werden auf dem Objektyp ausgeführt
        p.sub(10, 15);
    }
}

abstract class AParent {

    int add(int a, int b) {
        return a + b;
    }

    abstract int sub(int a, int b); // MUSS von der Kindklasse eingebaut werden
}

class AChild extends AParent {

    // Zugriff nicht restrektiver
    // gleiche Parameterliste (Datentypen, ihre Anzahl und Reihenfolge muss gleich sein)
    // Rückgabetyp im Methodenkopf MUSS gleich oder kovariant sein
        // primitive Rückgabetypen MÜSSEN gleich bleiben
        // kovariant = Komplexer Datentyp, Kindklasse des Originaltyps
    // Keine neuen CheckedExceptions
    @Override // Prüft, ob die Regeln für das Überschreiben eingehalten werden
    int add(int x1, int x2) {
        return (short)(x1 + x2);
    }

    @Override
    int sub(int x1, int x2) {
        return x1 - x2;
    }
}
