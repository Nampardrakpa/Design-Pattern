package com.taskmanager.factory;

import com.taskmanager.model.Priority;
import com.taskmanager.model.Task;
import java.time.LocalDate;

public interface TaskFactory {
    Task createTask(String title, String description, LocalDate dueDate);
}