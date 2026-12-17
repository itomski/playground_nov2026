package de.lubowiecki.patterns.singleton;

public class Connection {

    private String url;

    private boolean open;

    public Connection(String url) {
        this.url = url;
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
