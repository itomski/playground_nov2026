package de.lubowiecki.tests;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;

public class Test2b_2 {

    public static void main(String[] args) {

        String s = new String("ABC");
        s = null;

        s = "ABC";
        // s = null;

        String s2 = new String("ABC");
        System.out.println(s == s2);

        s2 = s2.intern(); // Auf Pool umleiten
        System.out.println(s == s2);


        Object obj = new int[10];

        System.out.println(Integer.MAX_VALUE);
        System.out.println(Integer.BYTES);
        System.out.println(Integer.SIZE);

        StringBuilder sb = new StringBuilder();
        char[] chars = {'A','B', 'C', 'D'};
        sb.append(chars, 0, 2);

        System.out.println();

        LocalDate ld = LocalDate.of(2000, 10, 15);
        //ld.plusDays(10);
        ld = ld.plusDays(10); // Referenz muss überschrieben werden
        System.out.println(ld);

        StringBuilder sb2 = new StringBuilder();
        // char[] chars2 = sb2.toCharArray();
        // sb2.trim();

        String str = "ABCD";
        char[] chars3 = str.toCharArray();
        str = str.trim();

        int[][] zahlen = new int[2][]; // {null, null}
        //Arrays.sort(zahlen[1]); // NullPointerException

        // s = String
        // d = Ganzzahlen (Dezimal)
        // f = Gleitkommazahlen (Float)
        System.out.printf("\n%10s \t%010d \t%10.2f", "ABC", 10, 99.5);

        for (/* 1 */ int i = 0; /* 2 */ i < 10; /* 4 */ i++) {
            System.out.println(i); /* 3 */
        }

        double[] dbs1 = {1, 5.1, 2.0, 7}; // ints werden per primitive widening zu doubles
        // Double[] dbs2 = {1, 5.1, 2.0, 7}; // Error: zuerst Autoboxing und danach komplex widening

        // Generische Typen MÜSSEN komplex sein
        // List<int> zahlen; // Error

        int[] arr;
        //arr = {1,2,3}; // Error
        arr = new int[]{1,2,3}; // Ok

        for(int i : new int[]{10,20,30}) {
            System.out.println(i);
        }

//        try {
//          //...
//        }
//        catch(IOException e) { // Error: keine IOException im try möglich
//
//        }

        System.out.println();

        StringBuilder sb1 = new StringBuilder("Moin");
        sb1.append("123");
        sb1.append("4");
        //sb1.setLength(2); // kürzen
        //sb1.setLength(10); // verlängern
        sb1.setLength(30); // verlängern, capacity = alte capacity * 2 + 2
        System.out.println(sb1);
        System.out.println(sb1.capacity());
        System.out.println(sb1.length());

        System.out.println();

        StringBox box = new StringBox();
        String erg = box.add("ABCD").add("EFG").add("12345").add("XYZ").toString();
        System.out.println(box);
        System.out.println(erg);

        int i = 0; // Scope ist main
        for (; i < 10; i++) {
            //...
        }
        System.out.println(i);

        int j = 0;
//        for(j : new int[]{2,3,4}) { // Error: Laufvariable muss im Kopf der Schleife deklariert werden!
//            //...
//        }

        //new ArrayList<>(100);


        short s1 = 9;
        double d1 = 10;
        String str1 = s1 == d1 ? "s1=d1" : ((s1==10)? "s1=10" : "nothing");
        System.out.print(str1);


        Integer x = null;
        // System.out.println(x == 1); // NullPointerException
        // System.out.println(x++); // NullPointerException

        System.out.println();

        int x2 = -10;
        System.out.println(x2 % 3);
        System.out.println(x2 % -3);

        System.out.println();

        x2 = 10;
        System.out.println(x2 % 3);
        System.out.println(x2 % -3);

        int x3 = +5;
    }
}

class StringBox {

    private String content = "";

    // Fluent-Methode
    public StringBox add(String text) {
        content += text;
        return this;
    }

    @Override
    public String toString() {
        return content;
    }
}
