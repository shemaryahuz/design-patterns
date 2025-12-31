package BehavioralPatterns.Observer.subscriber;

public class EmailNotificationListener implements Subscriber {
    private String email;

    public EmailNotificationListener(String email) {
        this.email = email;
    }

    @Override
    public void update(String filename) {
        System.out.println("Email to " + email + ": Someone has performed action on file " + filename);
    }
}
