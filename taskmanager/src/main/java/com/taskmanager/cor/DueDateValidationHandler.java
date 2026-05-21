package com.taskmanager.cor;

import com.taskmanager.model.Task;
import java.time.LocalDate;

public class DueDateValidationHandler extends ValidationHandler {
    @Override
    public boolean validate(Task task) {
        if (task.getDueDate() != null && task.getDueDate().isBefore(LocalDate.now())) {
            System.out.println("Validation failed: Due date is in the past");
            return false;
        }
        return validateNext(task);
    }
}