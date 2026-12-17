package de.lubowiecki.aufgaben.loesungen.a53;

public class App {

    public static void main(String[] args) {

        Thermostat t1 = new Thermostat("Bad");
        Thermostat t2 = new Thermostat("Wohnzimmer");
        Thermostat t3 = new Thermostat("Esszimmer");
        Thermostat t4 = new Thermostat("Kinderzimmer");

        System.out.println(t1.istEingeschaltet());
        System.out.println(t2.istEingeschaltet());
        System.out.println(t3.istEingeschaltet());
        System.out.println(t4.istEingeschaltet());

        System.out.println();

        GeneralSchalter schalter = new GeneralSchalter();
        schalter.add(t1, t2, t3, t4);

        Lampe l1 = new Lampe("Küche");
        schalter.add(l1);

        schalter.an();

        System.out.println(t1.istEingeschaltet());
        System.out.println(t2.istEingeschaltet());
        System.out.println(t3.istEingeschaltet());
        System.out.println(t4.istEingeschaltet());
        System.out.println(l1.istEingeschaltet());

        System.out.println();

        schalter.aus();
        System.out.println(t1.istEingeschaltet());
        System.out.println(t2.istEingeschaltet());
        System.out.println(t3.istEingeschaltet());
        System.out.println(t4.istEingeschaltet());
        System.out.println(l1.istEingeschaltet());
    }
}
