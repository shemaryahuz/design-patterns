package CreationalPatterns.FactoryMethod.creator;

import CreationalPatterns.FactoryMethod.product.Button;

public abstract class Dialog {
    public abstract Button createButton();

    public void render() {
        Button okButton = createButton();
        okButton.onClick("close dialog");
        okButton.render();
    }
}
