package com.taskmanager.strategy;

import com.taskmanager.model.Task;
import java.util.List;
import java.util.stream.Collectors;

public interface TaskFilterStrategy {
    List<Task> filter(List<Task> tasks);
}