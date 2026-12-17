package de.lubowiecki.aufgaben.loesungen.a53;

public class Lampe implements Schaltbar {

    private boolean eingeschaltet;

    private String bezeichnung;

    public Lampe(String bezeichnung) {
        this.bezeichnung = bezeichnung;
    }

    @Override
    public void einschalten() {
        eingeschaltet = true;
    }

    @Override
    public void ausschalten() {
        eingeschaltet = false;
    }

    @Override
    public boolean istEingeschaltet() {
        return eingeschaltet;
    }

    public String getBezeichnung() {
        return bezeichnung;
    }
}