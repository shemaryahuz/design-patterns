package BehavioralPatterns.Visitor;

import BehavioralPatterns.Visitor.shapes.Circle;
import BehavioralPatterns.Visitor.shapes.CompoundShape;
import BehavioralPatterns.Visitor.shapes.Dot;
import BehavioralPatterns.Visitor.shapes.Rectangle;
import BehavioralPatterns.Visitor.visitor.XMLExportVisitor;

public class Main {
    public static void main(String[] args) {
        Dot dot = new Dot(1, 10, 55);
        Circle circle = new Circle(2, 23, 15, 10);
        Rectangle rectangle = new Rectangle(3, 10, 17, 20, 30);

        CompoundShape compoundShape = new CompoundShape(4);
        compoundShape.add(dot);
        compoundShape.add(circle);
        compoundShape.add(rectangle);

        CompoundShape compoundShape2 = new CompoundShape(5);
        compoundShape2.add(dot);
        compoundShape.add(compoundShape2);

        XMLExportVisitor exportVisitor = new XMLExportVisitor();
        System.out.println(exportVisitor.export(circle, compoundShape));
    }
}
