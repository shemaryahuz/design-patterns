package BehavioralPatterns.Observer;

import BehavioralPatterns.Observer.publisher.Editor;
import BehavioralPatterns.Observer.subscriber.EmailNotificationListener;
import BehavioralPatterns.Observer.subscriber.LogOpenListener;

public class Main {
    public static void main(String[] args) {
        Editor editor = new Editor();

        LogOpenListener logger = new LogOpenListener("/path/to/log/file.txt");
        EmailNotificationListener emailListener = new EmailNotificationListener("admin@example.com");

        editor.events.subscribe("open", logger);
        editor.events.subscribe("save", emailListener);
        editor.events.subscribe("save", logger);

        editor.openFile("test.txt");
        editor.savefile();
    }
}
