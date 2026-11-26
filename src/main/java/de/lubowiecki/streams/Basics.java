package de.lubowiecki.streams;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Basics {

    public static void main(String[] args) {

        Stream<Integer> zahlen1 = Stream.of(1,3,5,17,22,19,-1,100);

        // int, long, double
        IntStream zahlen2 = IntStream.of(1,3,5,17,22,19,-1,100); // primitiv

        List<Integer> zahlenListe = new ArrayList<>();
        zahlenListe.addAll(List.of(1,3,5,17,22,19,-1,100));
        Stream<Integer> zahlen3 = zahlenListe.stream(); // Stream von Integer-Objekten

        int[] arr = {1,3,5,17,22,19,-1,100};
        IntStream zahlen4 = Arrays.stream(arr);

//        IntStream zahlen5 = IntStream.generate(() -> (int)(Math.random() * 10) + 1);
//        zahlen5.forEach(System.out::println);

        try {
            Stream<String> lines = Files.lines(Paths.get("datei.txt"));

            lines.map(s -> s.toUpperCase()) // Veränderung
                    .filter(s -> s.length() > 2) // Auswahl
                    .limit(10) // Limitierung
                    .distinct()
                    .forEach(s -> System.out.println(s));

            System.out.println();

            // IllegalStateException - Stream ist schon verbraucht
            // lines.forEach(s -> System.out.println(s));

        }
        catch (IOException e) {
            System.out.println("Problem");
        }

        zahlen2 = IntStream.of(1,3,5,17,22,19,-1,100);
        int sum = zahlen2.reduce(0, (a, b) -> a + b);
        System.out.println(sum);

        System.out.println();
        List<Integer> auswahl = zahlenListe.stream()
                                    .filter(w -> w > 10)
                                    .collect(Collectors.toList());
        System.out.println(auswahl);

        System.out.println(zahlenListe.stream().filter(w -> w > 10).count());
        System.out.println(zahlenListe.stream().filter(w -> w > 10).max((a, b) -> a - b));
        System.out.println(zahlenListe.stream().filter(w -> w > 10).min((a, b) -> a - b));

        System.out.println(zahlenListe.stream().anyMatch(w -> w > 0)); // Mind. 1 ist größer als 0
        System.out.println(zahlenListe.stream().allMatch(w -> w > 0)); // Alle sind größer als 0
        System.out.println(zahlenListe.stream().noneMatch(w -> w > 1000)); // Keins ist größer als 1000

        System.out.println(DoubleStream.of(17.5, 22, 19.8, -22, 99.1).sum());
        System.out.println(DoubleStream.of(17.5, 22, 19.8, -22, 99.1).average());

        System.out.println();

        Map<Boolean, List<Double>> werte = Stream.of(17.5, 22.0, 19.8, -22.0, 99.1, -18.0, 78.2)
                                                .collect(Collectors.partitioningBy(w -> w > 0.0));

        System.out.println(werte);

        System.out.println();

        Stream<String> namen = Stream.of("Peter", "Bruce", "Carol", "Natasha", "Steve", "Tony", "Scott");
        namen.parallel() // Mit mehreren Threads verarbeiten
                .sequential() // Vererbeitung mit nur einem Thread
                .forEach(s -> System.out.println(s));

    }
}
