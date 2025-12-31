package CreationalPatterns.Prototype;

import java.util.ArrayList;

import CreationalPatterns.Prototype.shapes.Circle;
import CreationalPatterns.Prototype.shapes.Rectangle;
import CreationalPatterns.Prototype.shapes.Shape;

public class Main {
    public static void main(String[] args) {
        ArrayList<Shape> shapes = setShapes();
        printShapes(shapes);
    }

    private static ArrayList<Shape> setShapes() {
        ArrayList<Shape> shapes = new ArrayList<>();

        Circle circle = new Circle();
        circle.setX(10);
        circle.setY(10);
        circle.setRadius(5);
        circle.setColor("red");

        Circle anotherCircle = (Circle) circle.clone();

        Rectangle rectangle = new Rectangle();
        rectangle.setX(20);
        rectangle.setY(20);
        rectangle.setWidth(10);
        rectangle.setHeight(15);
        rectangle.setColor("blue");

        Rectangle anotherRectangle = (Rectangle) rectangle.clone();

        shapes.add(circle);
        shapes.add(anotherCircle);
        shapes.add(rectangle);
        shapes.add(anotherRectangle);

        return shapes;
    }

    private static void printShapes(ArrayList<Shape> shapes) {
        for (Shape shape : shapes) {
            System.out.println(shape);
        }
    }
}
