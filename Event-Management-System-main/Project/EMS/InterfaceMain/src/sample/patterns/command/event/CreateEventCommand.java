package sample.patterns.command.event;

import sample.models.Event;
import sample.patterns.command.Command;
import sample.models.LoggedInUsers;

public class CreateEventCommand implements Command {
    private Event event;
    private boolean wasExecuted;
    private String venue_id;
    private String studio_id;
    private String menu_id;
    private String catering_id;
    private String media_id;

    public CreateEventCommand(Event event, String venue_id, String studio_id, String menu_id, String catering_id, String media_id) {
        this.event = event;
        this.wasExecuted = false;
        this.venue_id = venue_id;
        this.studio_id = studio_id;
        this.menu_id = menu_id;
        this.catering_id = catering_id;
        this.media_id = media_id;
    }

    @Override
    public void execute() {
        if (!wasExecuted) {
            event.bookEvent(LoggedInUsers.getCust_id(), venue_id, studio_id, menu_id, catering_id, media_id);
            wasExecuted = true;
        }
    }

    @Override
    public void undo() {
        if (wasExecuted) {
            event.deleteEvent();
            wasExecuted = false;
        }
    }
} 