package sample.patterns.command;

import java.util.Stack;

public class EventCommandInvoker {
    private Stack<Command> commandHistory;

    public EventCommandInvoker() {
        this.commandHistory = new Stack<>();
    }

    public void executeCommand(Command command) {
        command.execute();
        commandHistory.push(command);
    }

    public void undoLastCommand() {
        if (!commandHistory.isEmpty()) {
            Command command = commandHistory.pop();
            command.undo();
        }
    }

    public void clearHistory() {
        commandHistory.clear();
    }
} 