package de.lubowiecki.tests;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TestFinal_2 {

    // static int i = j;

    int k = j;

    static int j = 10;

    public static void main(String[] args) {

        int[] intArr = {1,2,3,4,5};

//        double[] dblArr = intArr; // kein primitive widening
//        Object[] objArr = intArr; // kein Autoboxing
//        Integer[] integerArr = intArr; // kein Autoboxing

        Object obj = intArr; // Ein Array IS-A Object

        Integer[] integerArr2 = {1,2,3,4}; // Enthält Wrapper-Objekte
//        Double[] doubleArray = integerArr2; // kein komplex Widening (Integer IS-NOT Double)
        Number[] numberArray = integerArr2; // komplex Widening (Integer IS-A Number)

        System.out.println();

        // Wird der Wertebereich eines Bytes überschritten, wird der Pool nicht verwendet
        Integer i1 = 120; // Byte-Pool (Für Ganzzahlen im Bereich -128 bis 127)
        Integer i2 = 120;
        System.out.println(i1 == i2);
        System.out.println(i1.equals(i2));

        System.out.println();

        StringBuilder sb = new StringBuilder(2_120_000_000);
        System.out.println(sb.capacity());
        sb.ensureCapacity((int)2_520_000_000l);
        System.out.println(sb.capacity());

        LocalDateTime ldt = LocalDateTime.now();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("DD.MM.yyyy HH:mm:ss");
        System.out.println(ldt.format(fmt)); // OK
        System.out.println(fmt.format(ldt)); // OK
    }
}
