package de.lubowiecki.tests;

import com.sun.source.tree.BreakTree;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Locale;

public class Test5_1 {

    public static void main(String[] args) {

        //int[] i, j; // beides sind vom Typ int-arrays
        //int i, j[]; // ein int und ein int-array
        int[] i, j[]; // ein int-array und ein 2d-int-array

        String[][] arr = new String[5][]; // {null, null, null, null, null}
        arr[1] = new String[2]; // {null, {null, null}, null, null, null}

        int[] arr2 = {1,2,3,4,5,6,7,8};
        int[] part1 = Arrays.copyOf(arr2, 10);
        System.out.println(Arrays.toString(part1));
        int[] part2 = Arrays.copyOf(arr2, 5);
        System.out.println(Arrays.toString(part2));

        String abc = "ABCDEFG";
        // char zeichen = abc.charAt(abc.length()); // StringIndexOutOfBoundsException

        if(true)
            if(false)
                System.out.println("....");
        else
                System.out.println("ABC");


        int erg1 = 5 / 2;
        System.out.println(erg1);

        double erg2 = 5 / 2; // int / int = int
        System.out.println(erg2);

        System.out.println(5.0 / 2); // double / int = double
        System.out.println(5 / 2.0);
        System.out.println(5.0 / 2.0);

        System.out.println();

        int k = 20;
        int j2 = 15;
        k = j2 + k++; // Postfix wird durch die Neuzuweisung überschrieben
        System.out.println(k);

        System.out.println();

        String input = "kunden";

        switch(input.trim().toUpperCase()) {

            case "SERVICE": {
                    int nr = 1; // Diese Deklaration ist für alle Cases gültig
                    System.out.println(nr);
                }
                break;

            case "TEAM": {
                    int nr = 2;
                    System.out.println(nr);
                }
                break;

            case "KUNDEN": {
                    int nr = 3;
                    System.out.println(nr);
                }
                break;

            default:
                System.out.println(0);
        }

        // NICHT PRÜFUNGSRELEVANT
        String str = switch(input.trim().toUpperCase()) {
            case "KUNDE" -> "ABC";
            default -> "...";
        };

        System.out.println();

        // Instanzmethoden werden auf dem Objekttyp ausgeführt
        // Statische Methoden werden auf dem Referenztyp ausgeführt
        // Eigenschaften werden aus dem Referenztyp gelesen

        // Referenztyp: A
        // Objekttyp: B
        A a = new B(); // B IS-A A
        System.out.println(a.zahl); // Eigenschaften: Referenztyp relevant
        a.doSomethingElse(); // Klassenmethode: Referenztyp relevant
        a.doSomething(); // Instanzmethode: Objekttyp relevant

        Object o = "lskadhdlsajds"; // String IS-A Object
        o = 100; // Integer IS-A Object
        o = new B(); // B IS-A Object

        final boolean ok;
        ok = true;
//        while(ok) {
//            //...
//        }
        System.out.println("ABC");

        Double d = 10.5;
        System.out.println(d.intValue());
        System.out.println(d.shortValue());
        System.out.println(d.byteValue());
        System.out.println(d.floatValue());
        System.out.println(d.longValue());
        System.out.println(d.doubleValue());

        System.out.println();

        long l1 = 10;
        long l2 = 3;
        System.out.println(Long.remainderUnsigned(l1, l2));
        System.out.println(Long.divideUnsigned(l1, l2));

        System.out.println();
        System.out.println(Integer.decode("012")); // Führende 0 = Oktal
        System.out.println(Integer.parseInt("012")); // Führende 0 wird ignoriert
        System.out.println(Integer.parseInt("012", 8)); // Zahlensystem wird vorgegeben

        String s1 = "Moin", s2 = "XYZ", s3;

        Object o2 = "Moin Moin";

        if(o2 instanceof String) { // Java prüft, ob der Objekttyp ein String ist
            System.out.println("Jup! Ist ein String");
            String text = (String) o2;
            System.out.println(text.toUpperCase());
        }

        if(o2 instanceof String text) { // Java prüft, ob der Objekttyp ein String ist und führt einen Cast aus
            System.out.println("Jup! Ist ein String");
            System.out.println(text.toUpperCase());
        }

        char[] ca = {'A','B','C'};
        String s4 = new String(ca); // String aus dem Char-Array
        StringBuilder sb = new StringBuilder();
        sb.append(ca);

        String part = String.copyValueOf(ca, 1, 2);
        System.out.println(part);

        char[] ca2 = new char[4];
        ca2[0] = 65;
        ca2[1] = 65;
        String out = "123456789";
        out.getChars(0,2, ca2, 0);
        for(char c : ca2) {
            System.out.println(c);
        }

        System.out.println();

        String[] parts = "A,B,C".split(",");
        System.out.println(Arrays.toString(parts));
        String str2 = String.join("-", parts);
        System.out.println(str2);

        LocalDate ld = LocalDate.now();
        LocalDateTime ldt = ld.atTime(11, 25);
    }
}

class A {

    int zahl = 10;

    void doSomething() {
        System.out.println("A: " + zahl);
    }

    // statische Methoden werden nicht überschrieben
    static void doSomethingElse() {
        System.out.println("A: static");
    }
}

class B extends A {

    int zahl = 20;

    void doSomething() {
        // Variablen werden zuerst lokal, dann in der gleichen Klasse, erst dann in der Elternklasse gesucht
        System.out.println("B: " + zahl);
    }

    static void doSomethingElse() {
        System.out.println("B: static");
    }
}
