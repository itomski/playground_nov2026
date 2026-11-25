package de.lubowiecki.tasks;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class TaskRepository {

    private static final String FILE = "tasks.ser";

    private List<Task> tasks;

    public TaskRepository() {
        readFromFile();
    }

    public List<Task> get() {
        return Collections.unmodifiableList(tasks); // Rückgabe als eine NICHT-VERÄNDERBARE Liste
    }

    public List<Task> getDone() {
        return getByFilter(t -> t.isDone());
    }

    public List<Task> getOpen() {
        return getByFilter(t -> !t.isDone());
    }

    private List<Task> getByFilter(Predicate<Task> filter) {
        List<Task> selection = tasks.stream()
                .filter(filter)
                .toList();

        return Collections.unmodifiableList(selection);
    }

    public void add(Task task) throws IOException {
        this.tasks.add(task);
        saveToFile();
    }

    public boolean deleteByNr(int nr) throws IOException {
        boolean deleted = tasks.removeIf(t -> t.getNr() == nr);
        saveToFile();
        return deleted;
    }

    private void saveToFile() throws IOException {
        try(ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE))) {
            out.writeObject(tasks); // Liste von Tasks wird in eine Datei gespeichert
        }
    }

    private void readFromFile() {
        try(ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE))) {
            tasks = (List<Task>) in.readObject();
        }
        catch(Exception e) {
            tasks = new ArrayList<>();
        }
    }
}