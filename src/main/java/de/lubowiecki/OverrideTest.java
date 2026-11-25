package de.lubowiecki;

import java.io.IOException;

public class OverrideTest {

    public static void main(String[] args) {

        Template t = new Template();
        t.machWas();

        System.out.println();

        Konkret k = new Konkret();
        k.machWas();

    }
}

class Template {

    public void machWas() {
        System.out.println("Template: machWas");
    }
}

class Konkret extends Template {

    // Geerbte Methode überschreiben
    // 1. Name der Methode MUSS gleich sein
    // 2. Parameterliste MUSS gleich sein
    // 3. Access-Modifier darf nicht restrektiver sein
    // 4. Rückgabe-Typ MUSS gleich sein... oder Ko-Variant
    // 5. Keine neuen Checked-Exceptions
    @Override
    public void machWas() {

    }
}
