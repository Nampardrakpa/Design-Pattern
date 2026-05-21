// UpdateTaskCommand.java
package com.taskmanager.command;

import com.taskmanager.model.Task;
import com.taskmanager.service.TaskService;

public class UpdateTaskCommand implements Command {
    private TaskService service;
    private Task task;

    public UpdateTaskCommand(TaskService service, Task task) {
        this.service = service;
        this.task = task;
    }

    @Override
    public void execute() {
        service.updateTask(task);
    }
}