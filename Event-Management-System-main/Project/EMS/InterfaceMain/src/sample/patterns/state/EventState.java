package sample.patterns.state;

public interface EventState {
    void approve(EventContext context);
    void reject(EventContext context);
    String getStatus();
} 