package BehavioralPatterns.Observer.publisher;

import BehavioralPatterns.Observer.subscriber.EventManager;

public class Editor {
    public EventManager events;
    private String filename;

    public Editor() {
        events = new EventManager("open", "svae");
    }

    public void openFile(String path) {
        filename = path;
        events.notify("open", filename);
    }

    public void savefile() {
        events.notify("save", filename);
    }
}
