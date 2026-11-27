package de.lubowiecki.tests;

public class Test1b {

    public static void main(String[] args) {

        int i = 10;
        int j = 20;

        System.out.println(i + "" + j);
        System.out.println("" + i + j);
        System.out.println("" + i * j); // Punkt vor Strich
        // System.out.println("" + i - j); // Kompiler-Error

        for (int k = 0, x = 10; k < 10; k++) {
            //...
        }

        int x = 10;

        for (;; System.out.println(x), x++) {
            //...
        }
    }
}
