package com.taskmanager.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import com.taskmanager.observer.TaskObserver;

public class Task {
    private String id;
    private String title;
    private String description;
    private LocalDate dueDate;
    private Priority priority;
    private TaskState state;
    private List<Task> subtasks = new ArrayList<>();
    private List<TaskObserver> observers = new ArrayList<>();

    // Constructor
    public Task(String title, String description, LocalDate dueDate, Priority priority) {
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.priority = priority;
        this.state = new PendingState();
    }

    // Getters and setters (explicit)
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }
    public TaskState getState() { return state; }
    public void setState(TaskState state) { this.state = state; }
    public List<Task> getSubtasks() { return subtasks; }

    // Composite methods
    public void addSubtask(Task subtask) { subtasks.add(subtask); }
    public void removeSubtask(Task subtask) { subtasks.remove(subtask); }
    public int getProgress() {
        if (subtasks.isEmpty()) return state.getStatus().equals("Completed") ? 100 : 0;
        long completed = subtasks.stream().filter(t -> t.getState().getStatus().equals("Completed")).count();
        return (int) ((completed * 100) / subtasks.size());
    }

    // Observer
    public void attach(TaskObserver observer) { observers.add(observer); }
    public void detach(TaskObserver observer) { observers.remove(observer); }
    public void notifyObservers(String event) {
        for (TaskObserver obs : observers) obs.update(this, event);
    }

    // State transitions
    public void nextState() { state.next(this); notifyObservers("State changed to " + state.getStatus()); }
    public void previousState() { state.previous(this); notifyObservers("State changed to " + state.getStatus()); }
}