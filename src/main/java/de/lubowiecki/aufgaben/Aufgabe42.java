package de.lubowiecki.aufgaben;

public class Aufgabe42 {

    public static void main(String[] args) {

        // aufgabe1();

        // aufgabe2();

        // aufgabe3();

        aufgabe4();
    }

    private static void aufgabe4() {

        ParentC pc = new Child();
        ParentI pi = (ParentI) pc;

        pc.m1();
        pc.m2();
        pi.m3();
        pi.m4();
    }

    private static void aufgabe3() {

        int[] arr = {1,2,3,4,5,6,7,8,9,10};

        // Statische Methode
        // print1(arr); // Aus der gleichen Klasse
        Aufgabe42.print1(arr); // Über den Klassennamen

        System.out.println();

        Aufgabe42 a42 = new Aufgabe42(); // Instanz
        a42.print2(arr); // Instanzmethode

    }

    public static void print1(int[] a) {
        for(int i : a)
            System.out.println(i);
    }

    public void print2(int[] a) {
        for(int i : a)
            System.out.println(i);
    }

    private static void aufgabe2() {

        int[] arr = {1,2,3,4,5,6,7,8,9,10};

//        for(int i : arr)
//            System.out.println(i);

//        int i = 0;
//        while(i < arr.length) {
//            System.out.println(arr[i]);
//            i++;
//        }

        int i = 0;
        do {
            System.out.println(arr[i]);
            i++;
        } while(i < arr.length);


    }

    private static void aufgabe1() {

//        for (int i = 0; i <= 20; i++) {
//            if(i == 10 || i == 15) continue;
//            System.out.println(i);
//            if(i == 18) break;
//        }

        int i = 0;
        while(i <= 20) {
            if(i == 10 || i == 15) {
                i++;
                continue;
            }
            System.out.println(i++);
            if(i > 18) break;
        }

//        int i = 0;
//        do {
//            System.out.println(i++);
//        } while (i <= 20);
    }


    /*
    1.1
    Produziere die Ausgabe von Zahlen zwischen 0 und 20 mit einer
        for-Schleife
        while-Schleife
        do-while-Schleife

    1.2
    Erweitere die Schleifen so, dass die Zahlen 10 und 15 ausgelassen werden

    1.3
    Erweitere die Schleifen so, dass sie nach der 18 per break abgebrochen wird


    2.
    Schreibe ein Array mit Zahlen 1 bis 10.
    Gibt sie mit einer
        for-Schleife
        while-Schleife
        do-while-Schleife
    aus

    3.
    Schreibe ein Array mit Zahlen 1 bis 10.
    Schreibe eine statische und eine instanzmethode Methode, die das Array entgegennimmt und ausgibt.
    Teste beide Methoden.

    4.
    Schreibe eine Klasse und ein Interface mit jeweils 2 Metoden.
    Eine Methode soll abstrakt sein und die andere konkret (funktionsfähig).

    Schreibe eine Klasse, die die andere Klasse erweitert ud das interface implementiert.
    Überschreibe alle 4 Methoden.
     */
}

abstract class ParentC {

    // ist eine Methode abstrakt, ist die ganze Klasse abstrakt
    abstract void m1(); // Abstrakte Methoden müssen in Klassen abstrakt markiert werden

    void m2() {
        System.out.println("ParentC: m2");
    }
}

interface ParentI {

    void m3();

    default void m4() { // In Interfaces müssen alle konkreten Methoden mit default markiert werden
        System.out.println("ParentI: m4");
    }
}

class Child extends ParentC implements ParentI {


    @Override
    void m1() {
        System.out.println("Child: m1");
    }

    @Override
    void m2() {
        System.out.println("Child: m2");
    }

    @Override
    public void m3() { // Alle Methoden vom Interface sind public
        System.out.println("Child: m3");
    }

    @Override
    public void m4() {
        System.out.println("Child: m4");
    }
}