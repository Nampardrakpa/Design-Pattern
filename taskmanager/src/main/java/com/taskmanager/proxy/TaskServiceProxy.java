package com.taskmanager.proxy;

import com.taskmanager.model.Task;
import com.taskmanager.service.TaskService;
import java.util.List;

public class TaskServiceProxy implements TaskService {
    private final TaskService realService;
    private final String currentUser;

    // This constructor is required (two arguments)
    public TaskServiceProxy(TaskService realService, String currentUser) {
        this.realService = realService;
        this.currentUser = currentUser;
    }

    @Override
    public void addTask(Task task) {
        if (!"admin".equals(currentUser)) {
            System.out.println("[PROXY] Access denied: only admin can add tasks");
            return;
        }
        System.out.println("[PROXY] Logging: addTask(" + task.getTitle() + ")");
        realService.addTask(task);
    }

    @Override
    public void updateTask(Task task) { realService.updateTask(task); }
    @Override
    public void deleteTask(String id) { realService.deleteTask(id); }
    @Override
    public Task getTask(String id) { return realService.getTask(id); }
    @Override
    public List<Task> getAllTasks() { return realService.getAllTasks(); }
}