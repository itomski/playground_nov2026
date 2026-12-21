package de.lubowiecki;

public class HidingTest {

    public static void main(String[] args) {

        CA ca = new CB();
        System.out.println(ca.zahl); // Referenztyp entscheidet
        System.out.println(ca.getZahl()); // Objekttyp entscheidet

        System.out.println();
        System.out.println(ca.zahl2); // Referenztyp entscheidet
        System.out.println(ca.getZahl2()); // Referenztyp entscheidet: static

        System.out.println();
        System.out.println(CA.zahl2);
        System.out.println(CA.getZahl2());

    }
}

class CA {

    int zahl = 10;
    static int zahl2 = 100;

    public int getZahl() {
        return zahl;
    }

    public static int getZahl2() {
        return zahl2;
    }
}

class CB extends CA {

    int zahl = 20;
    static int zahl2 = 200;

    public int getZahl() {
        // Variable wird in der Nähe der Methode gesucht
        return zahl;
    }

    public static int getZahl2() {
        return zahl2;
    }
}
