package CreationalPatterns.AbstractFactory.products;

public class MacCheckbox implements Checkbox {
    @Override
    public void paint() {
        System.out.println("Rendering a MacOS checkbox.");
    }
    
}
