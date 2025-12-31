package BehavioralPatterns.Command.commands;

import BehavioralPatterns.Command.editor.Editor;

public class CopyCommand extends Command {
    public CopyCommand(Editor editor) {
        super(editor);
    }

    @Override
    public boolean execute() {
        editor.clipboard = editor.textField.getSelectedText();
        System.out.println("Copied to clipboard: '" + editor.clipboard + "'");
        return false;
    }

}
