package de.lubowiecki;

import java.util.OptionalInt;

public class OptionalTest {

    public static void main(String[] args) {

        System.out.println(addPositiv(100));

        // Ausgeben, wenn vorhanden
        addPositivNext(200).ifPresent(System.out::println);
        System.out.println(addPositivNext(-20).orElse(0));

    }

    public static int addPositiv(int z) {
        if(z >= 0) {
            return z * z;
        }
        // Wird ein Rückgabetyp deklariert muss man einen Wert zurückgeben oder eine Exception werfen
        return -1;
    }

    public static OptionalInt addPositivNext(int z) {
        if(z >= 0) {
            return OptionalInt.of(z * z);
        }
        return OptionalInt.empty(); // Kein Rückgabewert
    }
}
