package de.lubowiecki.aufgaben.loesungen.a53;

public class Thermostat implements Schaltbar, Einstellbar {

    private int temperatur;

    private boolean eingeschaltet;

    private String bezeichnung;

    public Thermostat(String bezeichnung) {
        this.bezeichnung = bezeichnung;
    }

    @Override
    public void einstellen(int wert) {
        this.temperatur = wert;
    }

    @Override
    public int getEinstellung() {
        return temperatur;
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
