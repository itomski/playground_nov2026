package de.lubowiecki.threads;

public class ThreadTest2 {

    public static void main(String[] args) {

        System.out.println("START");

        Runnable aufgabe = () -> {
            for (int i = 0; i < 50; i++) {
                System.out.print(".");
                try {
                    Thread.sleep(500);
                }
                catch (InterruptedException e) {
                    System.out.println("Thread abgebrochen");
                }
            }
        };

        Thread t1 = new Thread(aufgabe);
        Thread t2 = new Thread(aufgabe);
        Thread t3 = new Thread(aufgabe);

        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join(); // main-Thread wartet auf das Ende von t1
            t2.join(); // main-Thread wartet auf das Ende von t2
            t3.join(); // main-Thread wartet auf das Ende von t3
        }
        catch (InterruptedException e) {
            System.out.println("Problem");
        }

        System.out.println("ENDE");
    }
}
