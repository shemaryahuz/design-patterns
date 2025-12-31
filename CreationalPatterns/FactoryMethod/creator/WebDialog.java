package CreationalPatterns.FactoryMethod.creator;

import CreationalPatterns.FactoryMethod.product.Button;
import CreationalPatterns.FactoryMethod.product.HTMLButton;

public class WebDialog extends Dialog {
    @Override
    public Button createButton() {
        return new HTMLButton();
    }
}
