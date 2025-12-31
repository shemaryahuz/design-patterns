package CreationalPatterns.AbstractFactory;

import CreationalPatterns.AbstractFactory.factories.GUIFactory;
import CreationalPatterns.AbstractFactory.products.Button;
import CreationalPatterns.AbstractFactory.products.Checkbox;

public class Application {
    private Button button;
    private Checkbox checkbox;

    public Application(GUIFactory factory) {
        button = factory.createButton();
        checkbox = factory.createCheckbox();
    }

    public void paint() {
        button.paint();
        checkbox.paint();
    }
}
