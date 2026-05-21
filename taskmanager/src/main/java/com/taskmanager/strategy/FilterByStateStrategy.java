package com.taskmanager.strategy;

import com.taskmanager.model.Task;
import java.util.List;
import java.util.stream.Collectors;

public class FilterByStateStrategy implements TaskFilterStrategy {
    private String state;
    public FilterByStateStrategy(String state) { this.state = state; }
    @Override
    public List<Task> filter(List<Task> tasks) {
        return tasks.stream().filter(t -> t.getState().getStatus().equalsIgnoreCase(state)).collect(Collectors.toList());
    }
}