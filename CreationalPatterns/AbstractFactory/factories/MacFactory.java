package CreationalPatterns.AbstractFactory.factories;

import CreationalPatterns.AbstractFactory.products.Button;
import CreationalPatterns.AbstractFactory.products.Checkbox;
import CreationalPatterns.AbstractFactory.products.MacButton;
import CreationalPatterns.AbstractFactory.products.MacCheckbox;

public class MacFactory implements GUIFactory {
    @Override
    public Button createButton() {
        return new MacButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new MacCheckbox();
    }
    
}
