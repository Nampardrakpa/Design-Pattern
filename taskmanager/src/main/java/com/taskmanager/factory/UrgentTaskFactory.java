package com.taskmanager.factory;

import com.taskmanager.model.Priority;
import com.taskmanager.model.Task;
import java.time.LocalDate;

public class UrgentTaskFactory implements TaskFactory {
    @Override
    public Task createTask(String title, String description, LocalDate dueDate) {
        return new Task(title, description, dueDate, Priority.HIGH);
    }
}