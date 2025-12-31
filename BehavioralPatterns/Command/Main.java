package BehavioralPatterns.Command;

import BehavioralPatterns.Command.editor.Editor;

public class Main {
    public static void main(String[] args) {
        Editor editor = new Editor();
        editor.init();

        System.out.println("Simple Text Editor with Command Pattern");
        System.out.println("Use Ctrl+C to Copy, Ctrl+X to Cut, Ctrl+V to Paste, Ctrl+Z to Undo.");
    }
}
