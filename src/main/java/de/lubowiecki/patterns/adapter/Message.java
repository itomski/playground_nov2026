package de.lubowiecki.patterns.adapter;

import java.time.LocalDate;

public class Message {

    private String name;
    private LocalDate datum;
    private String text;

    public Message(String name, String text) {
        this.name = name;
        this.text = text;
        this.datum = LocalDate.now();
    }

    public String getName() {
        return name;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public String getText() {
        return text;
    }
}
