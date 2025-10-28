package sample.patterns.observer;

import java.util.ArrayList;
import java.util.List;

public class NotificationService implements Subject {
    private static NotificationService instance;
    private List<Observer> observers;

    private NotificationService() {
        observers = new ArrayList<>();
    }

    public static NotificationService getInstance() {
        if (instance == null) {
            instance = new NotificationService();
        }
        return instance;
    }

    @Override
    public void registerObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String subject, String message, String recipient) {
        for (Observer observer : observers) {
            observer.update(subject, message, recipient);
        }
    }
} 