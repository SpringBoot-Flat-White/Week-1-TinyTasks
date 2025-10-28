package com.example.TinyTasks.model;

/**
 * Task entity representing a single todo item.
 * Immutable DTO-like class with title and completion status.
 */
public class Task {
    private final long id;
    private final String title;
    private boolean done;

    public Task(long id, String title) {
        this.id = id;
        this.title = title;
        this.done = false;
    }

    public Task(long id, String title, boolean done) {
        this.id = id;
        this.title = title;
        this.done = done;
    }

    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }

    @Override
    public String toString() {
        return "Task{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", done=" + done +
                '}';
    }
}
