package StructuralPatterns.Decorator.components;

public interface DataSource {
    void writeData(String data);

    String readData();
}
