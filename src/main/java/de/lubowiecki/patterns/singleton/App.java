package de.lubowiecki.patterns.singleton;

public class App {

    public static void main(String[] args) {

        Connection connection = new Connection("jdbc:mysql://localhost:9999/daten");
        connection.open();
        System.out.println("main: " + connection.getData());

        new App().m1(connection);
    }

    void m1(Connection c) {
        // braucht eine Connection
        System.out.println("m1: " + c.getData());
        m2(c);
    }

    void m2(Connection c) {
        // braucht eine Connection
        System.out.println("m2: " + c.getData());
        c.close();
        m3(c);
    }

    void m3(Connection c) {
        System.out.println("m3: " + c.getData());
    }
}
