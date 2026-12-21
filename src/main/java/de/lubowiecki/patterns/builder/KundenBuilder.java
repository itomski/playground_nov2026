package de.lubowiecki.patterns.builder;

import java.time.LocalDate;

public class KundenBuilder {

    private String vorname = "Unbekannt";
    private String nachname = "Unbekannt";
    private LocalDate geburtsdatum;
    private KundenArt art = KundenArt.TEST;

    public String getVorname() {
        return vorname;
    }

    public KundenBuilder setVorname(String vorname) {
        this.vorname = vorname;
        return this;
    }

    public String getNachname() {
        return nachname;
    }

    public KundenBuilder setNachname(String nachname) {
        this.nachname = nachname;
        return this;
    }

    public LocalDate getGeburtsdatum() {
        return geburtsdatum;
    }

    public KundenBuilder setGeburtsdatum(LocalDate geburtsdatum) {
        this.geburtsdatum = geburtsdatum;
        return this;
    }

    public KundenArt getArt() {
        return art;
    }

    public void setArt(KundenArt art) {
        this.art = art;
    }

    public Kunde build() {
        return new Kunde(vorname, nachname, geburtsdatum, art);
    }
}
