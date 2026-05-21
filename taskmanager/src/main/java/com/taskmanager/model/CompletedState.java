package com.taskmanager.model;

public class CompletedState implements TaskState {
    @Override
    public void next(Task task) { System.out.println("Task already completed"); }
    @Override
    public void previous(Task task) { task.setState(new InProgressState()); }
    @Override
    public String getStatus() { return "Completed"; }
}