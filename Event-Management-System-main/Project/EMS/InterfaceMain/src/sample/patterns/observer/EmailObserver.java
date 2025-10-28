package sample.patterns.observer;

import sample.utils.emailClass;

public class EmailObserver implements Observer {
    private static EmailObserver instance;

    private EmailObserver() {}

    public static EmailObserver getInstance() {
        if (instance == null) {
            instance = new EmailObserver();
        }
        return instance;
    }

    @Override
    public void update(String subject, String message, String recipient) {
        emailClass.sendEmail(subject, message, recipient);
    }
} 