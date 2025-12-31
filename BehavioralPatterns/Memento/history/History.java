package BehavioralPatterns.Memento.history;

import java.util.Stack;

import BehavioralPatterns.Memento.editor.Editor;

public class History {
    private Stack<Editor.Snapshot> history = new Stack<>();

    public void push(Editor.Snapshot snapshot) {
        history.push(snapshot);
        System.out.println("History: Saved state");
    }

    public Editor.Snapshot pop() {
        if (history.isEmpty()) {
            System.out.println("History: Nothing to undo");
            return null;
        }
        System.out.println("History: Restoring previous state");
        return history.pop();
    }

    public boolean isEmpty() {
        return history.isEmpty();
    }

    public int size() {
        return history.size();
    }
}
