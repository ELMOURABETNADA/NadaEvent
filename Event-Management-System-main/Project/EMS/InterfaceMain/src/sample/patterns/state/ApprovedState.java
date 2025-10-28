package sample.patterns.state;

import sample.DB.ManagerDB;
import sample.models.Event;

public class ApprovedState implements EventState {
    @Override
    public void approve(EventContext context) {
        // L'événement est déjà approuvé, pas besoin de changement
    }

    @Override
    public void reject(EventContext context) {
        Event event = context.getEvent();
        // Mettre à jour la base de données
        ManagerDB managerDB = new ManagerDB();
        managerDB.rejectEvent(event.getEvent_id());
        // Mettre à jour l'objet Event
        event.setApproved(0);
        // Changer l'état
        context.setState(new PendingState());
    }

    @Override
    public String getStatus() {
        return "Approuvé";
    }
} 