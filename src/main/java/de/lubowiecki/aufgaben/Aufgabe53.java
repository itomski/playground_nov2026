package de.lubowiecki.aufgaben;

public class Aufgabe53 {

    /*
    1.
    Schreibe jeweils 3 Implementierungen für die nachfolgenden Interfaces.

    2.
    Implementiere auch eine Klasse Thermostat, die Schaltbar und Einstellbar implementiert.
    - Der Einstellungswert steht für die Temperatur in Grad Celsius.
    - Zulässiger Bereich: 5 bis 30.

    Schreibe eine main-Methode, in der du eine Lampe und ein Thermostat erzeugst.
    Schalte beide ein, setze ihre Werte und gib den Zustand aus.

    Überlege, was bei einem ungültigen Einstellungswert passieren soll.
    Wirf dafür eine IllegalArgumentException.

    3.
    Baue eine Klasse GeneralSchalter dem mehrere Objekte vo Schaltbar zugewiesen werden könne
    und sie alle gemeinsam ein- oder ausgeschaltet werden können.
    (siehe Composite)
     */
}

interface Schaltbar {
    void einschalten();
    void ausschalten();
    boolean istEingeschaltet();
}

interface Einstellbar {
    void einstellen(int wert);
    int getEinstellung();
}

interface Vernetzbar {
    void verbinden(String netzwerk);
    boolean istVerbunden();
}