package de.lubowiecki.aufgaben.loesungen.a46;

public class ChunkUtil {

    private ChunkUtil() {
    }

    public static String[] chunk(String text, int partNum) {

        if(text.length() < partNum)
            throw new IllegalArgumentException("Text ist zu kurz für die gewünschte Anzahl Teile");

        String[] parts = new String[partNum];

        int anzahlZeichenProPart = text.length() / partNum;

        int start = 0;
        int end = anzahlZeichenProPart;

        for (int i = 0; i < parts.length; i++) {
            if(i == parts.length -1) { // Letzter Teil
                parts[i] = text.substring(start); // Rest mitnehmen
                break;
            }

            parts[i] = text.substring(start, end);
            start += anzahlZeichenProPart;
            end += anzahlZeichenProPart;
        }
        return parts;
    }

    public static String firstChunk(String text, int partNum) {
        String[] parts = chunk(text, partNum);
        return parts[0];
    }

    public static String lastChunk(String text, int partNum) {
        String[] parts = chunk(text, partNum);
        return parts[parts.length - 1];
    }
}
