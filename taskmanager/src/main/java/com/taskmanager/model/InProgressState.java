package com.taskmanager.model;

public class InProgressState implements TaskState {
    @Override
    public void next(Task task) { task.setState(new CompletedState()); }
    @Override
    public void previous(Task task) { task.setState(new PendingState()); }
    @Override
    public String getStatus() { return "In Progress"; }
}