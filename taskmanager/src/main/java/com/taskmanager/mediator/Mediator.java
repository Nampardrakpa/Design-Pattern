package com.taskmanager.mediator;

import com.taskmanager.model.Task;

public interface Mediator {
    void notify(Object sender, String event, Task task);
}