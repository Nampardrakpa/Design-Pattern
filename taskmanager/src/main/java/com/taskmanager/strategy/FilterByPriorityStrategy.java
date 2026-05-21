package com.taskmanager.strategy;

import com.taskmanager.model.Priority;
import com.taskmanager.model.Task;
import java.util.List;
import java.util.stream.Collectors;

public class FilterByPriorityStrategy implements TaskFilterStrategy {
    private Priority priority;
    public FilterByPriorityStrategy(Priority priority) { this.priority = priority; }
    @Override
    public List<Task> filter(List<Task> tasks) {
        return tasks.stream().filter(t -> t.getPriority() == priority).collect(Collectors.toList());
    }
}