package StructuralPatterns.Composite;

import java.awt.*;
import java.util.ArrayList;

import StructuralPatterns.Composite.shapes.Shape;
import StructuralPatterns.Composite.shapes.Circle;
import StructuralPatterns.Composite.shapes.CompoundShape;
import StructuralPatterns.Composite.shapes.Dot;
import StructuralPatterns.Composite.shapes.Rectangle;

public class Main {
    public static void main(String[] args) {
        ArrayList<Shape> shapes = getShapes();
        drawShapes(shapes);
    }

    public static ArrayList<Shape> getShapes() {

        ArrayList<Shape> shapes = new ArrayList<>();

        Dot dot = new Dot(1, 2);
        Circle circle = new Circle(5, 3, 10);
        Rectangle rectangle = new Rectangle(10, 15, 20, 30);

        CompoundShape compoundShape = new CompoundShape();
        compoundShape.add(dot);
        compoundShape.add(rectangle);

        CompoundShape anotherCompoundShape = new CompoundShape();
        anotherCompoundShape.add(circle);
        anotherCompoundShape.add(rectangle);

        shapes.add(dot);
        shapes.add(circle);
        shapes.add(rectangle);
        shapes.add(compoundShape);
        shapes.add(anotherCompoundShape);

        return shapes;
    }

    public static void drawShapes(ArrayList<Shape> shapes) {
        Graphics graphics = null;
        for (Shape shape : shapes) {
            shape.move(10, 10);
            shape.draw(graphics);
        }
    }
}
