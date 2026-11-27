package de.lubowiecki.db;

public class Produkt {

    private int id;
    private String name;
    private String beschreibung;
    private double preis;

    public Produkt() {
    }

    public Produkt(String name, String beschreibung, double preis) {
        this.name = name;
        this.beschreibung = beschreibung;
        this.preis = preis;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBeschreibung() {
        return beschreibung;
    }

    public void setBeschreibung(String beschreibung) {
        this.beschreibung = beschreibung;
    }

    public double getPreis() {
        return preis;
    }

    public void setPreis(double preis) {
        this.preis = preis;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Produkt{");
        sb.append("id=").append(id);
        sb.append(", name='").append(name).append('\'');
        sb.append(", beschreibung='").append(beschreibung).append('\'');
        sb.append(", preis=").append(preis);
        sb.append('}');
        return sb.toString();
    }
}
