package com.taskmanager.model;

public interface TaskState {
    void next(Task task);
    void previous(Task task);
    String getStatus();
}