package de.lubowiecki.tests;

public class Test4_1 {

    public static void main(String[] args) {

        System.out.println(+10);
        System.out.println(-10);
        System.out.println(~10); // bit
        System.out.println(!true); // logisch
        int x = 10;
        System.out.println(++x); // nur auf variablen
        System.out.println(--x); // nur auf variablen

        int _ = 123;
        int _xyz = 123;
        int $ = 123;

        Boolean b1 = true; // Autoboxing
        boolean b2 = b1; // Auto-Unboxing

        Integer i = Integer.valueOf(100); // Boxing
        int i2 = i.intValue(); // Unboxing
        double d2 = i.doubleValue(); // Unboxing und widening

        Double d = Double.valueOf(100.5);
        Boolean b = Boolean.valueOf(true); // Einpacken(Boxing) per Methode
        b = Boolean.valueOf("TRue"); // case in-sensitiv
        b = Boolean.valueOf("ABC"); // alles andere als true ist automatisch false
        System.out.println(b);
        b2 = b.booleanValue(); // Auspacken(Unboxing) per Methode

        int x2 = 10;
        System.out.println(x2 > 10 ? "Moin" : 100);
//        int erg1 = x2 > 10 ? "Moin" : 100;
//        String erg2 = x2 > 10 ? "Moin" : 100;




    }
}
