package de.lubowiecki.tests;

import java.util.Arrays;

public class Test6_1 {

    public static void main(String[] args) {

        System.out.println(Arrays.toString(args));

        StringBuilder sb = new StringBuilder("ABCDEFG");
        sb.append("H");
        int idxStart = sb.indexOf("B");
        int idxEnd = sb.indexOf("H");
        String str = sb.substring(idxStart, idxEnd);
        System.out.println(str);

        System.out.println();

        String[] arr = new String[][]{{null}, new String[]{"a", "b", "c"}, {new String()}}[0];

        System.out.println();

        Kurs[] kurse = {new Kurs(), new Kurs(), new Kurs()};
        kurse[1].name = "OCA";
        kurse[2].name = "JCEP";

        for(Kurs k : kurse) {
            k = new Kurs(); // Keine Änderung am Original
        }

        for(Kurs k : kurse) {
            System.out.println(k);
        }

        System.out.println();

        String str2 = "ABC";
        str2.substring(1,5);

        AbCd[] a5 = new AbCd[10];

        Byte b1 = 100;
        long l1 = 100l;
        Long l2 = 50l;

        while(b1 < 50)
            System.out.println("...");

//        do
//            System.out.println("...");
//            l1 = 200l;
//        while(b1 < 50);

    }
}

class Kurs {
    String name = "Java";

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Kurs{");
        sb.append("name='").append(name).append('\'');
        sb.append('}');
        return sb.toString();
    }
}

interface AbCd {
}