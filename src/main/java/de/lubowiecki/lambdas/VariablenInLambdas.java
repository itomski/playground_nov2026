package de.lubowiecki.lambdas;

import java.util.ArrayList;
import java.util.List;

public class VariablenInLambdas {

    static int k = 40;

    public static void main(String[] args) {

        // void doTheJob()
        Job j1 = () -> System.out.println("Buchhaltung");

        List<String> list = new ArrayList<>();

        // Wird eine lokale Variable im Lambda verwendet
            // MUSS sie final
            // ORDER effektiv final sein

        // finale / effektiv finale primitive Variablen dürfen keinen neuen Wert zugewiesen bekommen
        int i = 10;
        final int j = 20;

        Job j2 = () -> {
            System.out.println(i);
            System.out.println(j);
            System.out.println(k);
            list.add("Thing");
        }; // Semikolon muss ran

        // i = 20; // Folge: i ist nicht mehr effektiv final
        // j = 30; // Error: Kann nicht geändert werden, da j final
        k = 50; // Klassen- und Instanzvariablen dürfen geändert werden

        j1.doTheJob();
        j2.doTheJob();

        System.out.println();

        NextJob<String> j3 = s -> System.out.println(s instanceof String);
        NextJob<Integer> j4 = (ii) -> System.out.println(ii.doubleValue());
        NextJob<Boolean> j5 = (Boolean b) -> System.out.println(b); // Klammer notwendig, Typ muss gleich generischem Typ sein
        //NextJob<Parent> j6 = (Child c) -> System.out.println(c); // Error: Typ muss gleich generischem Typ sein

        System.out.println();

        // List<Parent> objekte1 = new ArrayList<Child>(); // Error: Generischer Typ MUSS auf beiden seite gleich sein
        List<Parent> objekte2 = new ArrayList<>(); // Wird auf der rechten Seite der generische Typ weggelassen, ist er gleich der linken Seite
    }
}

@FunctionalInterface
interface Job {
    void doTheJob();
}

@FunctionalInterface
interface NextJob<T> {
    void doTheJob(T t);
}

class Parent {
}

class Child extends Parent {
}