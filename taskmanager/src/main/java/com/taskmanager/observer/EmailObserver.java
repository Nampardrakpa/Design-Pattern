package com.taskmanager.observer;

import com.taskmanager.model.Task;

public class EmailObserver implements TaskObserver {
    @Override
    public void update(Task task, String event) {
        System.out.println("[EMAIL] Sending notification about task '" + task.getTitle() + "': " + event);
    }
}