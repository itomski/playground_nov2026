package de.lubowiecki;

import java.util.Arrays;

public class ValueVsReference {

    public static void main(String[] args) {

        int i = 10;
        int[] j = {1,2,3};
        String s = "ABC";

        System.out.println(i);
        System.out.println(Arrays.toString(j));
        System.out.println(s);

        change(i);
        change(j);
        change(s);

        System.out.println(i);
        System.out.println(Arrays.toString(j));
        System.out.println(s);
    }

    private static void change(int v) {
        v = 20; // Lokale Kopie wird geändert
    }

    private static void change(int[] v) {
        v[1] = 20; // Objekt hinter der Referenz wird geändert
    }

    private static void change(String v) {
        // Immutable Objekte werden nicht geändert, sondern ein neues Objekt erzeugt und die Referenz versetzt
        v = "CDE";
    }
}
