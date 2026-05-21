package com.taskmanager.service;

import com.taskmanager.model.Task;
import com.taskmanager.singleton.TaskManager;
import org.springframework.stereotype.Service;
import java.util.List;   // <-- ADD THIS IMPORT

@Service
public class TaskServiceImpl implements TaskService {
    private TaskManager taskManager = TaskManager.getInstance();

    @Override
    public void addTask(Task task) { taskManager.addTask(task); }
    @Override
    public void updateTask(Task task) { taskManager.updateTask(task); }
    @Override
    public void deleteTask(String id) { taskManager.deleteTask(id); }
    @Override
    public Task getTask(String id) { return taskManager.getTask(id); }
    @Override
    public List<Task> getAllTasks() { return taskManager.getAllTasks(); }
}