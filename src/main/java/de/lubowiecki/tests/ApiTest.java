package de.lubowiecki.tests;

import java.time.Period;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ApiTest {

    public static void main(String[] args) {

        List<String> werte = new ArrayList<>(List.of("Peter", "Bruce", "Carol"));
        Object[] arr1 = werte.toArray(); // Liefert ein Object-Array

        String[] arr2 = new String[1];

        // Ist das vorgegebene Array groß genug, wird es verwendet
        // Ist es zu klein, wird ein passendes vom gleichn Typ erzeugt
        arr2 = werte.toArray(arr2); // Liefert ein Array vom Parameter-Typ
        System.out.println(Arrays.toString(arr2));

        // Wird kein generischer Typ vorgegeben, wird Object verwendet
        List list = new ArrayList<>();
        list.add(1); // Integer -> Object
        list.add(10.5); // Double -> Object
        list.add("String..."); // String -> Object

        int z = new Xyz().abc();

        Period p = Period.ofDays(200);
        System.out.println(p.normalized());
        p = Period.ofMonths(200);
        System.out.println(p.normalized());

        System.out.println();

        StringBuilder sb = new StringBuilder("ABCDEFGH");
        System.out.println(sb);

        char[] zeichen = new char[5];

        //sb.getChars(0,5, zeichen, 1);
        System.out.println(Arrays.toString(zeichen));

        System.out.println();

        String[] strArr = {"A", "B", "C"};
        String str = String.join("-", strArr);
        System.out.println(str);

        str = String.join("#", "A", "B", "C");
        System.out.println(str);


    }
}

class Xyz {

    int abc() {
        return 10;
    }
}