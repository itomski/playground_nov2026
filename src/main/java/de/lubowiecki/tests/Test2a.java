package de.lubowiecki.tests;

import java.io.IOException;

public class Test2a {

    public static void main(String[] args) {

//        try {
//            //...
//        }
//        catch(IOException e) { // Error: Im try kann keine IOException entstehen
//            //...
//        }


        int[] arr = new int[-10]; // NegativeArraySizeException

        try {
            //...
        }
        catch(RuntimeException e) { // OK: Kann immer gefangen werden
            //...
        }

        try {
            //...
        }
        catch(Exception e) { // OK: Kann immer gefangen werden, obwohl sie checked ist
            //...
        }
    }

    // Mit throws kann jede Exception angekündigt werden, egal ob diese in der Methode tatsächlich entstehen kann

    public static void machWas1() throws Exception {
        //...
    }

    public static void machWas2() throws IOException {
        //...
    }

    public static void machWas3() throws RuntimeException {
        //...
    }

}
