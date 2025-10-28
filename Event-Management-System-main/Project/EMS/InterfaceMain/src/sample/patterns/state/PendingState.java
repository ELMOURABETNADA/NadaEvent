package sample.patterns.state;

import sample.DB.ManagerDB;
import sample.models.Event;

public class PendingState implements EventState {
    @Override
    public void approve(EventContext context) {
        Event event = context.getEvent();
        // Mettre à jour la base de données
        ManagerDB managerDB = new ManagerDB();
        managerDB.approveEvent(event.getEvent_id());
        // Mettre à jour l'objet Event
        event.setApproved(1);
        // Changer l'état
        context.setState(new ApprovedState());
    }

    @Override
    public void reject(EventContext context) {
        // L'événement est déjà en attente, pas besoin de changement
    }

    @Override
    public String getStatus() {
        return "En attente d'approbation";
    }
} 