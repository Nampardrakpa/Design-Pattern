package com.taskmanager.command;

import java.util.Stack;

public class CommandInvoker {
    private Stack<Command> history = new Stack<>();
    public void executeCommand(Command cmd) {
        cmd.execute();
        history.push(cmd);
    }
    // undo not required but can be added
}