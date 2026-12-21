package de.lubowiecki.patterns.builder;

import java.time.LocalDate;

public class App {

    public static void main(String[] args) {

        Kunde k1 = new Kunde("Peter", "Parker", LocalDate.of(1995, 10, 7), KundenArt.PRIVAT);
        System.out.println(k1.getVorname());
        System.out.println(k1);
        System.out.println();

        KundenBuilder builder = new KundenBuilder();
//        builder.setVorname("Bruce")
//                .setNachname("Banner")
//                .setGeburtsdatum(LocalDate.now())
//                .setArt(KundenArt.BUSINESS);

        builder.setArt(KundenArt.BUSINESS);

        Kunde k2 = builder.build();
        System.out.println(k2);
        System.out.println();

        Kunde k3 = builder.build();
        System.out.println(k3);
        System.out.println();

        builder.setArt(KundenArt.PRIVAT);
        Kunde k4 = builder.build();
        System.out.println(k4);
        System.out.println();

        Kunde k5 = builder.build();
        System.out.println(k5);
        System.out.println();

    }
}
