package de.lubowiecki.patterns.singleton;

public class CounterTest {

    public static void main(String[] args) {

        Counter c = Counter.getInstance();
        c.up();

        Counter.getInstance().up();

        Counter c2 = Counter.getInstance();
        c2.up();

        machWas();

        System.out.println();

        System.out.println(c.get());
        System.out.println(c2.get());
        System.out.println(Counter.getInstance().get());
    }

    public static void machWas() {
        Counter.getInstance().up();
    }
}
