package de.lubowiecki.threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorTest {

    public static void main(String[] args) {

        // Aufgaben werden nach einander abgearbeitet
        //ExecutorService service = Executors.newSingleThreadExecutor(); // Erzeugt einen Workerthread

        // Aufgaben können parallel ausgeführt werden
        // Wenn Aufgabenanzahl die Anzhal der Workerthreads übersteigt, werden diese abgearbeitet
        // sobald eine Aufgabe fertig ist
        // ExecutorService service = Executors.newFixedThreadPool(2); // Erzeugt 2 Workerthreads

        // Erzeugt so viele Threads, dass alle Aufgaben gleichzeitig abgearbeitet werden können
        ExecutorService service = Executors.newCachedThreadPool(); // Erzeugt passende Anzahl von Workerthreads

        Runnable aufgabe = () -> {
            for (int i = 0; i < 10; i++) {
                System.out.println(Thread.currentThread() + ": " + i);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    System.out.println("Problem");
                }
            }
        };

        service.execute(aufgabe);
        service.execute(aufgabe);
        service.execute(aufgabe);
        service.execute(aufgabe);

        service.shutdown(); // Muss beendet werden
    }
}
