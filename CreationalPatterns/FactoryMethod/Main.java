package CreationalPatterns.FactoryMethod;

import CreationalPatterns.FactoryMethod.creator.Dialog;
import CreationalPatterns.FactoryMethod.creator.WebDialog;
import CreationalPatterns.FactoryMethod.creator.WindowsDialog;

public class Main {
    private static Dialog dialog;

    public static void main(String[] args) {
        configure();
        runBusinessLogic();
    }

    private static void configure() {
        String osName = System.getProperty("os.name").toLowerCase();
        if (osName.contains("win")) {
            dialog = new WindowsDialog();
        } else {
            dialog = new WebDialog();
        }
    }

    private static void runBusinessLogic() {
        dialog.render();
    }
}