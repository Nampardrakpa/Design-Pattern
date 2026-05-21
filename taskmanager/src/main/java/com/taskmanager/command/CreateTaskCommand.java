package com.taskmanager.command;

import com.taskmanager.model.Task;
import com.taskmanager.service.TaskService;

public class CreateTaskCommand implements Command {
    private TaskService service;
    private Task task;

    public CreateTaskCommand(TaskService service, Task task) {
        this.service = service;
        this.task = task;
    }

    @Override
    public void execute() {
        service.addTask(task);
    }
}