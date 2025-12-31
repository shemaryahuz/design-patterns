package CreationalPatterns.FactoryMethod.product;

public class WindowsButton implements Button {
    @Override
    public void render() {
        System.out.println("Rendering Windows Button");
    }

    public void onClick(String action) {
        System.out.println("Windows Button clicked! Action: " + action);
    }
}
