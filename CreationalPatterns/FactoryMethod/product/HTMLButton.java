package CreationalPatterns.FactoryMethod.product;

public class HTMLButton implements Button {

    @Override
    public void render() {
        System.out.println("<button>HTML Button</button>");
    }

    @Override
    public void onClick(String action) {
        System.out.println("HTML Button clicked! Action: " + action);
    }
    
}
