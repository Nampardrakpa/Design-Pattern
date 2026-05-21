package com.taskmanager.observer;

import com.taskmanager.model.Task;

public class LoggingObserver implements TaskObserver {
    @Override
    public void update(Task task, String event) {
        System.out.println("[LOG] Task '" + task.getTitle() + "' -> " + event);
    }
}