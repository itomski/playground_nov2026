package de.lubowiecki.tests;

import java.util.Arrays;

public interface MainInterface {

    public static void main(String[] args) {
        System.out.println("...");

        StringBuilder sb = new StringBuilder();
        sb.equals(sb);

        String s = "";

        Abc abc = new Abc();
        System.out.println(abc.i);
        System.out.println(Abc.i);

        //Double d = 10.0/2.5;
        Double d = -10.0/0.0;
        //Double d = 0.0/0.0;
        System.out.println(d);
        if(d.isInfinite()) {
            System.out.println("Division durch 0");
        }

        if(d.isNaN()) {
            System.out.println("0 durch 0");
        }

        long l1 = 3; // ok: prmitive widening
        //Long l2 = 3; // error: Autoboxing int zu Integer, komplex widening


        int[] arr = {1,4,5,6,9};

        for(int i : new int[]{1,2,3,4,5}) {
            System.out.println(i);
        }

        final int[] arr1 = new int[5];
        arr1[2] = 20;
        System.out.println(Arrays.toString(arr1));
        // arr1 = new int[8]; // Referenz darf nicht geändert werden

        int[] arr2 = {1,2,3,4}; // Ok: Deklaration und Zuweisung
        // arr2 = {5,3,7}; // Error: Zuweisung, Literal nur bei gleichzeitiger Deklaration erlaubt
        arr2 = new int[]{5,3,7}; // Ok

        int[][] arr3 = new int[2][2]; // {{0,0}, {0,0}}
        int[][] arr4 = new int[2][]; // {null, null}


    }
}

class Abc {
    static int i = 100;
}
