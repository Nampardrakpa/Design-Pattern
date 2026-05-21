package com.taskmanager.adapter;

public class OldTask {
    private String name;
    private String details;
    private String deadline; // yyyy-mm-dd

    public OldTask(String name, String details, String deadline) {
        this.name = name;
        this.details = details;
        this.deadline = deadline;
    }

    // Getters (required by TaskAdapter)
    public String getName() { return name; }
    public String getDetails() { return details; }
    public String getDeadline() { return deadline; }
}