package com.taskmanager.command;

import com.taskmanager.service.TaskService;

public class DeleteTaskCommand implements Command {
    private TaskService service;
    private String taskId;   // String, not Task

    public DeleteTaskCommand(TaskService service, String taskId) {
        this.service = service;
        this.taskId = taskId;
    }

    @Override
    public void execute() {
        service.deleteTask(taskId);
        System.out.println("Deleted task with id: " + taskId);
    }
}