package de.lubowiecki.threads;

public class ThreadTest1 {

    public static void main(String[] args) {

        System.out.println(Thread.currentThread().getName() + ": START");

        Counter counter = new Counter();

        // void run()
        Runnable a1 = () -> {
            for (int i = 0; i < 20; i++) {
                counter.up();
                counter.down();
            }
        };

        Runnable a2 = () -> {
            for (int i = 0; i < 20; i++) {
                counter.up();
                counter.down();
            }
        };

        Runnable a3 = () -> {
            for (int i = 0; i < 20; i++) {
                counter.up();
                counter.down();
            }
        };

        // Thread ist ein Container um eine Aufgabe getrennt von dem Rest zu starten

        // Die Aufgaben in einem eigenen Thread blockieren nicht mehr den Main-Thread
        new Thread(a1).start(); // Startet die Aufgabe im eigenen Thread (Sub-Prozess)
        new Thread(a2).start();
        new Thread(a3).start();

        try {
            Thread.sleep(2000);
            System.out.println(counter.getCount());
        }
        catch (InterruptedException e) {
            System.out.println("Problem");
        }

        System.out.println(Thread.currentThread().getName() + ": ENDE");
        // Wartet bis alle anderen Threads beendet sind

    }
}

class Counter {

    int count = 0;

    void up() {
        count++;
    }

    void down() {
        count--;
    }

    public int getCount() {
        return count;
    }
}
