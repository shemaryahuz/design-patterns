package CreationalPatterns.AbstractFactory.factories;

import CreationalPatterns.AbstractFactory.products.Button;
import CreationalPatterns.AbstractFactory.products.Checkbox;

public interface GUIFactory {
    Button createButton();
    Checkbox createCheckbox();
}
