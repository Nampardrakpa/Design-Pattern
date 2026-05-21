package com.taskmanager.template;

import com.taskmanager.model.Task;

public abstract class TaskProcessorTemplate {
    public final void process(Task task) {
        validate(task);
        preProcess(task);
        execute(task);
        postProcess(task);
    }
    protected abstract void validate(Task task);
    protected void preProcess(Task task) { System.out.println("Pre-processing " + task.getTitle()); }
    protected abstract void execute(Task task);
    protected void postProcess(Task task) { System.out.println("Post-processing " + task.getTitle()); }
}