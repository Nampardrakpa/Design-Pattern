package com.taskmanager.controller;

import com.taskmanager.command.*;
import com.taskmanager.cor.*;
import com.taskmanager.factory.*;
import com.taskmanager.model.*;
import com.taskmanager.proxy.TaskServiceProxy;
import com.taskmanager.service.TaskServiceImpl;
import com.taskmanager.singleton.TaskManager;
import com.taskmanager.strategy.*;
import com.taskmanager.mediator.TaskMediator;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@Controller
public class TaskController {
    private final TaskServiceImpl realService = new TaskServiceImpl();
    private final TaskServiceProxy proxy = new TaskServiceProxy(realService, "admin");
    private final CommandInvoker invoker = new CommandInvoker();
    private final TaskMediator mediator = new TaskMediator();
    private final ValidationHandler validationChain;

    public TaskController() {
        // build chain of responsibility
        TitleValidationHandler titleHandler = new TitleValidationHandler();
        DueDateValidationHandler dateHandler = new DueDateValidationHandler();
        titleHandler.setNext(dateHandler);
        validationChain = titleHandler;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/tasks")
    public String listTasks(@RequestParam(required = false) String filterBy,
                            @RequestParam(required = false) String filterValue,
                            Model model) {
        List<Task> tasks = proxy.getAllTasks();
        // Strategy pattern
        if (filterBy != null && filterValue != null) {
            TaskFilterStrategy strategy = null;
            if ("priority".equals(filterBy)) {
                strategy = new FilterByPriorityStrategy(Priority.valueOf(filterValue.toUpperCase()));
            } else if ("state".equals(filterBy)) {
                strategy = new FilterByStateStrategy(filterValue);
            }
            if (strategy != null) tasks = strategy.filter(tasks);
        }
        model.addAttribute("tasks", tasks);
        return "view-tasks";
    }

    @GetMapping("/new-task")
    public String showCreateForm(Model model) {
        model.addAttribute("task", new Task("", "", LocalDate.now(), Priority.MEDIUM));
        return "task-form";
    }

    @PostMapping("/create-task")
    public String createTask(@ModelAttribute Task task, @RequestParam String factoryType) {
        // Factory pattern
        TaskFactory factory;
        if ("urgent".equals(factoryType)) factory = new UrgentTaskFactory();
        else factory = new BasicTaskFactory();
        Task newTask = factory.createTask(task.getTitle(), task.getDescription(), task.getDueDate());

        // Chain of Responsibility validation
        if (!validationChain.validate(newTask)) {
            return "redirect:/tasks?error=validation";
        }

        // Command pattern
        Command createCmd = new CreateTaskCommand(realService, newTask);
        invoker.executeCommand(createCmd);

        // Mediator notification
        mediator.notify(this, "TaskCreated", newTask);

        // Observer is attached inside Task? We attach observers in real usage
        newTask.attach(new com.taskmanager.observer.LoggingObserver());
        newTask.notifyObservers("Task created");

        return "redirect:/tasks";
    }

    @PostMapping("/delete/{id}")
    public String deleteTask(@PathVariable String id) {
        Task task = realService.getTask(id);   // get the task first (if needed for logging)
        Command deleteCmd = new DeleteTaskCommand(realService, id);  // pass id, not task
        invoker.executeCommand(deleteCmd);
        return "redirect:/tasks";
    }

    @PostMapping("/next-state/{id}")
    public String nextState(@PathVariable String id) {
        Task t = realService.getTask(id);
        if (t != null) t.nextState();
        return "redirect:/tasks";
    }
}