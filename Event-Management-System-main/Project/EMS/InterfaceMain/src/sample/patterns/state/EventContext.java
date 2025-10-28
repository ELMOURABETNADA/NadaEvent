package sample.patterns.state;

import sample.models.Event;

public class EventContext {
    private EventState state;
    private Event event;

    public EventContext(Event event) {
        this.event = event;
        // Initialiser l'état en fonction de la valeur approved dans la base de données
        this.state = "Yes".equals(event.getApproved()) ? new ApprovedState() : new PendingState();
    }

    public void approve() {
        state.approve(this);
    }

    public void reject() {
        state.reject(this);
    }

    public String getStatus() {
        return state.getStatus();
    }

    public void setState(EventState state) {
        this.state = state;
    }

    public Event getEvent() {
        return event;
    }
} 