package com.taskmanager.model;

public class PendingState implements TaskState {
    @Override
    public void next(Task task) { task.setState(new InProgressState()); }
    @Override
    public void previous(Task task) { System.out.println("Already in Pending state"); }
    @Override
    public String getStatus() { return "Pending"; }
}