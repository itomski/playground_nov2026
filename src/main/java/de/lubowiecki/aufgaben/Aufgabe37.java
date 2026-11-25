package de.lubowiecki.aufgaben;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.*;

public class Aufgabe37 {

    /*
    Schreibe für jeden der folgenden Buld-In-Functional-Interfaces eine Implementierung

    Consumer (BiConsumer)
    Function (BiFunction, UnaryOperator, BinaryOperator)
    Supplier
    Predicate

    // für int, double, long (und boolean)
    IntConsumer
    DoubleUnaryOperator
    LongSupplier
    IntPredicate
    IntToDoubleFunction (primitiv int zu primitiv double)...
     */


    public static void main(String[] args) {

        // Consumer<T> - Verarbeitet einen Eingangswert
        // void accept(T t);
        Consumer<String> cons1 = s -> System.out.println(s);

        // BiConsumer<T, U> - Verarbeitet zwei Eingangswerte
        // void accept(T t, U u);
        BiConsumer<Integer, String> cons2 = (i, s) -> System.out.println(i + s);

        // Function<T, R> - Transformiert einen Wert
        // R apply(T t);
        Function<String, Integer> func1 = s -> Integer.parseInt(s);

        // BiFunction<T, U, R> - Transformiert zwei Werte
        // R apply(T t, U u);
        BiFunction<String, String, Integer> func2 = (s1, s2) -> Integer.parseInt(s1) + Integer.parseInt(s2);

        // UnaryOperator<T> - Transformiert einen Wert, Eingangs und Rückgabetyp sind gleich
        // T apply(T t);
        UnaryOperator<String> op1 = s -> s.trim().toLowerCase();

        // BinaryOperator<T>  - Transformiert zwei Werte, Eingangstypen und der Rückgabetyp sind gleich
        // T apply(T t, T u);
        BinaryOperator<String> op2 = (s1, s2) -> (s1 + s2).trim().toUpperCase();

        // Supplier<T> - Produziert einen Wert
        // T get();
        Supplier<List<Integer>> zahlen = () -> {
            List<Integer> liste = new ArrayList<>(List.of(0,1,2,3,4,5,6,7,8,9));
            Collections.shuffle(liste);
            return liste;
        };

        System.out.println(zahlen.get());

        // Predicate<T> - Testet einen Wert
        // boolean test(T t);
        Predicate<Integer> test1 = i -> i < 100;
        System.out.println(test1.test(125));
        System.out.println(test1.test(12));

        int a = 3, b = 5, c, d; // 4 int-Variablen

        int[] x1, y1; // 2 Array-Variablen
        int[][] x2, y2; // 2 2D-Array-Variablen
        int x3[], y3; // 1 Array-Variablen und 1 int-Variable
        int[] x4[], y4; // 1 2D-Array-Variablen und 1 Array-Variable

        String s = "XYZ";
        // Integer i = (Integer) s; // Kompiler-Error

        Object o = "XYZ"; // Ok: String ist ein Objekt
        Integer j = (Integer) o; // Ok: Integer ist auch ein Objekt: Zur Laufzeit eine ClassCastException

    }
}
