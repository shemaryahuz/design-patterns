package BehavioralPatterns.Command.commands;

public class PasteCommand extends Command {
    public PasteCommand(BehavioralPatterns.Command.editor.Editor editor) {
        super(editor);
    }

    @Override
    public boolean execute() {
        if (editor.clipboard == null || editor.clipboard.isEmpty()) {
            System.out.println("Clipboard is empty, nothing to paste.");
            return false;
        }

        backup();
        editor.textField.insert(editor.clipboard, editor.textField.getCaretPosition());
        System.out.println("Pasted from clipboard: '" + editor.clipboard + "'");
        return true;
    }

}
