package de.lubowiecki.patterns.singleton;

public class ConnectionSigleton {

    // Eager
    private static final ConnectionSigleton instance = new ConnectionSigleton();

    private String url;

    private boolean open;

    // Deaktiviert die direkte Instanzierung
    private ConnectionSigleton() {
    }

    public static ConnectionSigleton getInstance() {
        return instance;
    }

    public boolean isOpen() {
        return open;
    }

    public void open() {
        this.open = true;
    }

    public void close() {
        this.open = false;
    }

    public String getData() {
        if(!open) throw new IllegalStateException("Verbindung ist geschlossen");
        return "ABCDEFGH...";
    }
}
