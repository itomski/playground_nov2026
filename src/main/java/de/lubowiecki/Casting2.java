package de.lubowiecki;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Casting2 {

    static {
        int[] arr = null;
        System.out.println(arr[2]);
    }

    static void main() {

        // Upcasting - Zuweisung von Objekten einer Kindklasse auf Referenzen der Elternklasse
        // Erfolgt automatisch
        Number n1 = 100; // int Autoboxing zu Integer, Upcasting auf Number
        List<String> l1 = new ArrayList<>(); // List ist das Interface, das von ArrayList implementiert wird
        Object o1 = new Person(); // Person IS-A Object

        // Downcast - Referenz von einer Elternklasse auf die Kindklasse erweitern
        // Eine ClassCastException kann entstehen
        Person p1 = (Person) o1;

        int[] arr = new int[4];
        // Nur Objekte haben Methoden und Eigenschaften (Felder)
        // Member - Inventar einer Klasse (Eigenschaften und Methoden)

        Object o2 = arr; // Upcast

        int[] arr1 = {1,2,3};
        int[] arr2 = {1,2,3};
        System.out.println(arr1 == arr2); // == (Bei Objekten) Ist es das gleiche Objekt auf dem Heap?
        System.out.println(arr1.equals(arr2)); // == Methode von Objekt ist nicht richtig überschrieben, daher wie ==
        System.out.println(Arrays.equals(arr1, arr2)); // Vergleicht den Inhalt
        // System.out.println(Arrays.deepEquals(arr1, arr2)); // Vergleicht auch die Elemente mit equals. Elemente müssen Objekte sein

    }
}
