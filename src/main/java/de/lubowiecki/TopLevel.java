package de.lubowiecki;

// Top-Level Klasse: nur public und package-private erlaubt.
// Dürfen NICHT statisch sein!
public class TopLevel {

    // Innere Klassen: alle Access-Modifier erlaubt
    // Dürfen statisch sein!
    class Inner {

    }

    private void machWas() {

        // Keine Access-Modifier erlaubt
        class Local {

        }
    }
}
