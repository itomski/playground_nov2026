package de.lubowiecki.patterns.adapter;

import java.time.format.DateTimeFormatter;

public class MessageBoard {

    private StringBuilder content = new StringBuilder();

    private static final String SEPARATOR = "---------------------------------------------------\n";

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    public void pin(Message message) {
        content.append(message.getDatum().format(DATE_FMT)).append("\n")
                .append(message.getName()).append("\n")
                .append(message.getText()).append("\n")
                .append(SEPARATOR);
    }

    public String display() {
        return content.toString();
    }
}
