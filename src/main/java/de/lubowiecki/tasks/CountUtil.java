package de.lubowiecki.tasks;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CountUtil {

    private static int count;

    private static final Path FILE = Path.of("count.txt");

    static { // statischer Initializer: Belegt statische Variablen mit Werten
        count = load();
    }

    private CountUtil() { // Verhindert die Instanzierung
    }

    public static int get() throws IOException {
        int nr = ++count; // Hochzählen
        save(); // In Datei speichern
        return nr;
    }

    public static int load() {
        try {
            return Integer.parseInt(Files.readString(FILE));
        }
        catch (IOException e) {
            return 0;
        }
    }

    public static void save() throws IOException {
        Files.writeString(FILE, Integer.toString(count));
    }
}
