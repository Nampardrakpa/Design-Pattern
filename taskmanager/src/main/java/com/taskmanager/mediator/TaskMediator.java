package com.taskmanager.mediator;

import com.taskmanager.model.Task;
import com.taskmanager.observer.LoggingObserver;
import com.taskmanager.observer.EmailObserver;
import com.taskmanager.singleton.TaskManager;
import java.util.ArrayList;
import java.util.List;

public class TaskMediator implements Mediator {
    private List<Object> colleagues = new ArrayList<>();

    public TaskMediator() {
        colleagues.add(new LoggingObserver());
        colleagues.add(new EmailObserver());
    }

    @Override
    public void notify(Object sender, String event, Task task) {
        System.out.println("[Mediator] Event: " + event + " on task " + task.getTitle());
        for (Object obs : colleagues) {
            if (obs instanceof LoggingObserver) ((LoggingObserver) obs).update(task, event);
            if (obs instanceof EmailObserver) ((EmailObserver) obs).update(task, event);
        }
    }
}