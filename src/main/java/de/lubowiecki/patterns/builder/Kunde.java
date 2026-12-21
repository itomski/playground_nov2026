package de.lubowiecki.patterns.builder;

import java.time.LocalDate;

// immutable
public class Kunde {

    private final String vorname;
    private final String nachname;
    private final LocalDate geburtsdatum;
    private final KundenArt art;

    public Kunde(String vorname, String nachname, LocalDate geburtsdatum, KundenArt art) {
        this.vorname = vorname;
        this.nachname = nachname;
        this.geburtsdatum = geburtsdatum;
        this.art = art;
    }

    public String getVorname() {
        return vorname;
    }

    public String getNachname() {
        return nachname;
    }

    public LocalDate getGeburtsdatum() {
        return geburtsdatum;
    }

    public KundenArt getArt() {
        return art;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Kunde{");
        sb.append("vorname='").append(vorname).append('\'');
        sb.append(", nachname='").append(nachname).append('\'');
        sb.append(", geburtsdatum=").append(geburtsdatum);
        sb.append(", art=").append(art);
        sb.append('}');
        return sb.toString();
    }
}
