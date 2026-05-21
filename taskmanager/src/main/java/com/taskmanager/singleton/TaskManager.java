package com.taskmanager.singleton;

import com.taskmanager.model.Task;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class TaskManager {
    private static TaskManager instance;
    private ConcurrentHashMap<String, Task> tasks = new ConcurrentHashMap<>();

    private TaskManager() {}

    public static synchronized TaskManager getInstance() {
        if (instance == null) instance = new TaskManager();
        return instance;
    }

    public void addTask(Task t) { tasks.put(t.getId(), t); }
    public void updateTask(Task t) { tasks.put(t.getId(), t); }
    public void deleteTask(String id) { tasks.remove(id); }
    public Task getTask(String id) { return tasks.get(id); }
    public List<Task> getAllTasks() { return new ArrayList<>(tasks.values()); }
}