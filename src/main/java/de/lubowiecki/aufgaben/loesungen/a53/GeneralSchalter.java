package de.lubowiecki.aufgaben.loesungen.a53;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GeneralSchalter {

    private List<Schaltbar> objekte = new ArrayList<>();

    public void add(Schaltbar objekt) {
        objekte.add(objekt);
    }

    public void add(Schaltbar... objekt) {
        objekte.addAll(Arrays.asList(objekt));
    }

    public void an() {
        for(Schaltbar o : objekte) {
            o.einschalten();
        }
    }

    public void aus() {
        for(Schaltbar o : objekte) {
            o.ausschalten();
        }
    }
}
