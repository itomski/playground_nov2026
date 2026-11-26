package de.lubowiecki.tasks;

import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class CliController {

    private final Scanner scanner = new Scanner(System.in);

    private static final String MAIN = """
                                    
                                    # Hauptmenü
                                    1. Liste der Aufgaben
                                    2. Aufgaben verwalten
                                    3. Liste exportieren
                                    0. Programm verlassen
                                    
                                    """;

    private static final String SUB1 = """
                                    
                                    # Aufgaben anzeigen
                                    1. Alle
                                    2. Nur offene
                                    3. Nur erledigte
                                    0. Zurück
                                    
                                    """;

    private static final String SUB2 = """
                                    
                                    # Aufgaben verwalten
                                    1. Neue Aufgabe erstellen
                                    2. Aufgabe löschen
                                    3. Aufgabe als erledigt markieren
                                    4. Aufgabe als NICHT erledigt markieren
                                    5. Aufgabe bearbeiten
                                    0. Zurück
                                    
                                    """;

    private static final String SUB3 = """
                                    
                                    # Aufgaben exportieren
                                    1. CSV
                                    2. JSON
                                    3. EXCEL
                                    0. Zurück
                                    
                                    """;

    private static final String INVALID_INPUT = """
                                                Ungültig!
                                                
                                                """;

    private static final String ROW_TPL = "| %4s | %15s | %20s | %16s | %8s |\n";

    private static final DateTimeFormatter DATETIME_FMT = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    private TaskRepository taskRepository = new TaskRepository();

    public void start() {

        app: while(true) {
            System.out.println(MAIN);

            int input = getInput("Auswahl: ");

            switch(input) {
                case 1 -> startSub1();
                case 2 -> startSub2();
                case 3 -> startSub3();
                case 0 -> {
                    System.out.println("Programm wird beendet");
                    break app;
                }
                default -> System.out.println(INVALID_INPUT);
            }
        }
    }

    private void startSub1() {

        app: while(true) {
            System.out.println(SUB1);

            int input = getInput("Auswahl: ");

            switch(input) {
                case 1 -> printTasks(taskRepository.get());
                case 2 -> printTasks(taskRepository.getOpen());
                case 3 -> printTasks(taskRepository.getDone());
                case 0 -> {
                    System.out.println("Zurück zum Hauptmenü");
                    break app;
                }
                default -> System.out.println(INVALID_INPUT);
            }
        }
    }

    private void startSub2() {

        app: while(true) {
            System.out.println(SUB2);

            int input = getInput("Auswahl: ");

            switch(input) {
                case 1 -> {
                    try {
                        Task t = new Task();
                        System.out.print("Titel: ");
                        t.setTitle(scanner.nextLine());
                        System.out.print("Beschreibung: ");
                        t.setDescription(scanner.nextLine());

                        taskRepository.add(t);
                        System.out.println("Aufgabe wurde hinzugefügt");
                    }
                    catch(Exception e) {
                        System.out.println("Problem beim Speichern");
                    }
                }
                case 2 -> {
                    int nr = getInput("Aufgabe mit welcher Nummer soll gelöscht werden? ");
                    try {
                        if (taskRepository.deleteByNr(nr)) {
                            System.out.println("Aufgabe wurde gelöscht.");
                        } else {
                            System.out.println("Keine Aufgabe mit der genannten Nummer gefunden.");
                        }
                    }
                    catch(Exception e) {
                        System.out.println("Problem beim Löschen");
                    }
                }
                case 3 -> System.out.println("Status der Aufgabe verändern");
                case 4 -> System.out.println("Aufgabe wird bearbeitet");
                case 0 -> {
                    System.out.println("Zurück zum Hauptmenü");
                    break app;
                }
                default -> System.out.println(INVALID_INPUT);
            }
        }
    }

    private void startSub3() {

        app: while(true) {
            System.out.println(SUB3);

            int input = getInput("Auswahl: ");

            switch(input) {
                case 1 -> System.out.println("CSV Export erfolgt");
                case 2 -> System.out.println("JSON Export erfolgt");
                case 3 -> System.out.println("Excel Export erfolgt");
                case 0 -> {
                    System.out.println("Zurück zum Hauptmenü");
                    break app;
                }
                default -> System.out.println(INVALID_INPUT);
            }
        }
    }

    private int getInput(String label) {
        while(true) {
            System.out.print(label);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            }
            catch (NumberFormatException e) {
                System.out.println(INVALID_INPUT);
            }
        }
    }

    private static void printTasks(List<Task> tasks) {

        if(tasks.size() == 0) {
            System.out.println("Keine Aufgaben vorhanden\n");
            return;
        }

        for(Task t : tasks) {
            System.out.printf(
                    ROW_TPL,
                    t.getNr(),
                    t.getTitle(),
                    t.getDescription(),
                    t.getCreatedAt().format(DATETIME_FMT),
                    t.isDone() ? "erledigt" : "offen"
            );
        }
    }
}
