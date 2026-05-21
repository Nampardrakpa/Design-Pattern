package com.taskmanager.adapter;

import com.taskmanager.model.Priority;
import com.taskmanager.model.Task;
import java.time.LocalDate;

public class TaskAdapter {
    public static Task fromOldTask(OldTask oldTask) {
        return new Task(oldTask.getName(), oldTask.getDetails(), 
                        LocalDate.parse(oldTask.getDeadline()), Priority.LOW);
    }
}