package com.taskmanager.observer;

import com.taskmanager.model.Task;

public interface TaskObserver {
    void update(Task task, String event);
}