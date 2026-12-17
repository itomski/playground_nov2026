package de.lubowiecki.patterns.singleton;

public class App2 {

    public static void main(String[] args) {

        ConnectionSigleton connection = ConnectionSigleton.getInstance();
        connection.open();
        System.out.println("main: " + connection.getData());
        new App2().m1();
    }

    void m1() {
        // braucht eine Connection
        System.out.println("m1: " + ConnectionSigleton.getInstance().getData());
        m2();
    }

    void m2() {
        // braucht eine Connection
        System.out.println("m2: " + ConnectionSigleton.getInstance().getData());
        m3();
    }

    void m3() {
        System.out.println("m3: " + ConnectionSigleton.getInstance().getData());
    }
}
