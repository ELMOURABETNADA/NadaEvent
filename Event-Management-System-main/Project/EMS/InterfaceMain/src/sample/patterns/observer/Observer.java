package sample.patterns.observer;

public interface Observer {
    void update(String subject, String message, String recipient);
} 