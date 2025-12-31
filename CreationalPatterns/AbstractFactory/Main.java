package CreationalPatterns.AbstractFactory;

import CreationalPatterns.AbstractFactory.factories.GUIFactory;
import CreationalPatterns.AbstractFactory.factories.MacFactory;
import CreationalPatterns.AbstractFactory.factories.WinFactory;

public class Main {
    public static void main(String[] args) {
        Application app = configureApplication();
        app.paint();
    }

    public static Application configureApplication() {
        String osName = System.getProperty("os.name").toLowerCase();
        GUIFactory factory;

        if (osName.contains("win")) {
            factory = new WinFactory();
        } else if (osName.contains("mac")) {
            factory = new MacFactory();
        } else {
            throw new UnsupportedOperationException("Error! Unknown operating system.");
        }

        return new Application(factory);
    }
}
