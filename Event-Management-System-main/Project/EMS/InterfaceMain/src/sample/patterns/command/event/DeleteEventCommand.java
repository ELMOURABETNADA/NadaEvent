package sample.patterns.command.event;

import sample.models.Event;
import sample.patterns.command.Command;

public class DeleteEventCommand implements Command {
    private Event event;
    private boolean wasExecuted;

    public DeleteEventCommand(Event event) {
        this.event = event;
        this.wasExecuted = false;
    }

    @Override
    public void execute() {
        if (!wasExecuted) {
            event.deleteEvent();
            wasExecuted = true;
        }
    }

    @Override
    public void undo() {
        if (wasExecuted) {
            // Implémenter la logique de restauration si nécessaire
            wasExecuted = false;
        }
    }
} 