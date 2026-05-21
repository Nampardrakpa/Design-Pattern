package com.taskmanager.cor;

import com.taskmanager.model.Task;

public class TitleValidationHandler extends ValidationHandler {
    @Override
    public boolean validate(Task task) {
        if (task.getTitle() == null || task.getTitle().trim().isEmpty()) {
            System.out.println("Validation failed: Title is empty");
            return false;
        }
        return validateNext(task);
    }
}