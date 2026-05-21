package com.taskmanager.cor;

import com.taskmanager.model.Task;

public abstract class ValidationHandler {
    protected ValidationHandler next;
    public void setNext(ValidationHandler next) { this.next = next; }
    public abstract boolean validate(Task task);
    protected boolean validateNext(Task task) {
        if (next == null) return true;
        return next.validate(task);
    }
}