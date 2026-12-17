package de.lubowiecki.patterns.singleton;

public class Counter {

    private int count;

    // Lazy

    // SINGLETON INVENTAR
    private static Counter instance;

    // SINGLETON INVENTAR
    private Counter() {
    }

    // SINGLETON INVENTAR - Nicht Threadsave
    public static Counter getInstance() {
        if(instance == null) {
            instance = new Counter();
        }
        return instance;
    }

    public void up() {
        count++;
    }

    public void down() {
        count++;
    }

    public int get() {
        return count;
    }
}
