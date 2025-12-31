package CreationalPatterns.AbstractFactory.factories;

import CreationalPatterns.AbstractFactory.products.Button;
import CreationalPatterns.AbstractFactory.products.Checkbox;
import CreationalPatterns.AbstractFactory.products.WinButton;
import CreationalPatterns.AbstractFactory.products.WinCheckbox;

public class WinFactory implements GUIFactory {
    @Override
    public Button createButton() {
        return new WinButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new WinCheckbox();
    }
    
}
