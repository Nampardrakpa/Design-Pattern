package com.taskmanager.service;

import com.taskmanager.model.Task;
import java.util.List;

public interface TaskService {
    void addTask(Task task);
    void updateTask(Task task);
    void deleteTask(String id);
    Task getTask(String id);
    List<Task> getAllTasks();
}