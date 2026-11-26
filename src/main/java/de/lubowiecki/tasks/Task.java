package de.lubowiecki.tasks;

import java.io.IOException;
import java.io.Serializable;
import java.time.LocalDateTime;

// Muss als serialisierbar markiert werden
public class Task implements Serializable {

    private int nr;
    private String title;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime doneAt;

    public Task() throws IOException {
        nr = CountUtil.get();
        createdAt = LocalDateTime.now();
    }

    public Task(String title, String description) throws IOException {
        this(); // Ruft den parameterlosen Konstruktor auf
        this.title = title;
        this.description = description;
    }

    public int getNr() {
        return nr;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getDoneAt() {
        return doneAt;
    }

    public boolean isDone() {
        return doneAt != null;
    }

    public void toggleDone() {
        if(doneAt != null) {
            doneAt = null;
        }
        else {
            doneAt = LocalDateTime.now();
        }
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Task{");
        sb.append("nr=").append(nr);
        sb.append(", title='").append(title).append('\'');
        sb.append(", description='").append(description).append('\'');
        sb.append(", createdAt=").append(createdAt);
        sb.append(", doneAt=").append(doneAt);
        sb.append('}');
        return sb.toString();
    }
}
