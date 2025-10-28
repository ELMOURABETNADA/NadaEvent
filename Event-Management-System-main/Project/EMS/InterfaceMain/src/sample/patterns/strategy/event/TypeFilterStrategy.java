package sample.patterns.strategy.event;

import sample.models.Event;
import sample.patterns.strategy.FilterStrategy;

public class TypeFilterStrategy implements FilterStrategy<Event> {
    @Override
    public boolean filter(Event event, String searchText) {
        if (searchText == null || searchText.isEmpty()) {
            return true;
        }
        return event.getType().toLowerCase().contains(searchText.toLowerCase());
    }
} 