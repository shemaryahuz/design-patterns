package BehavioralPatterns.Observer.subscriber;

public class LogOpenListener implements Subscriber {
    private String logFileName;

    public LogOpenListener(String logFileName) {
        this.logFileName = logFileName;
    }

    @Override
    public void update(String filename) {
        System.out.println("Save to log " + logFileName + ": Someone has performed action on file " + filename);
    }
}
