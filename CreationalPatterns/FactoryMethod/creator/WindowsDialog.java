package CreationalPatterns.FactoryMethod.creator;

import CreationalPatterns.FactoryMethod.product.Button;
import CreationalPatterns.FactoryMethod.product.WindowsButton;

public class WindowsDialog extends Dialog {
    @Override
    public Button createButton() {
        return new WindowsButton();
    }
    
}
