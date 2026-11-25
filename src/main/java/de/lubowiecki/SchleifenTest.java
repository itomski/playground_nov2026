package de.lubowiecki;

public class SchleifenTest {

    public static void main(String[] args) {

        for (int i = 0; i < 10; i++ /* vdhfkdf */);

        // System.out.println(i); // i ist out of scope

        /*
        for (int i = 0; i < 10; i++, System.out.println(i));
         */

    }
}
