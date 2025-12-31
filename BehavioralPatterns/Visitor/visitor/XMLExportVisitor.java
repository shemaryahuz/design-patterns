package BehavioralPatterns.Visitor.visitor;

import BehavioralPatterns.Visitor.shapes.Circle;
import BehavioralPatterns.Visitor.shapes.CompoundShape;
import BehavioralPatterns.Visitor.shapes.Dot;
import BehavioralPatterns.Visitor.shapes.Rectangle;
import BehavioralPatterns.Visitor.shapes.Shape;

public class XMLExportVisitor implements Visitor {
    @Override
    public String visitDot(Dot dot) {
        return "<dot>" + "\n" +
                "    <id>" + dot.getId() + "</id>" + "\n" +
                "    <x>" + dot.getX() + "</x>" + "\n" +
                "    <y>" + dot.getY() + "</y>" + "\n" +
                "</dot>";
    }

    @Override
    public String visitCircle(Circle circle) {
        return "<circle>" + "\n" +
                "    <id>" + circle.getId() + "</id>" + "\n" +
                "    <x>" + circle.getX() + "</x>" + "\n" +
                "    <y>" + circle.getY() + "</y>" + "\n" +
                "    <radius>" + circle.getRadius() + "</radius>" + "\n" +
                "</circle>";
    }

    @Override
    public String visitRectangle(Rectangle rectangle) {
        return "<rectangle>" + "\n" +
                "    <id>" + rectangle.getId() + "</id>" + "\n" +
                "    <x>" + rectangle.getX() + "</x>" + "\n" +
                "    <y>" + rectangle.getY() + "</y>" + "\n" +
                "    <width>" + rectangle.getWidth() + "</width>" + "\n" +
                "    <height>" + rectangle.getHeight() + "</height>" + "\n" +
                "</rectangle>";
    }

    @Override
    public String visitCompoundShape(CompoundShape compoundShape) {
        StringBuilder sb = new StringBuilder();
        sb.append("<compound_shape>" + "\n");
        sb.append("    <id>" + compoundShape.getId() + "</id>" + "\n");
        for (Shape shape : compoundShape.getChildren()) {
            String xml = shape.accept(this);
            xml = "    " + xml.replace("\n", "\n    ") + "\n";
            sb.append(xml);
        }
        sb.append("</compound_shape>");
        return sb.toString();
    }

    public String export(Shape... shapes) {
        StringBuilder sb = new StringBuilder();
        sb.append("<?xml version=\"1.0\" encoding=\"utf-8\"?>\n");
        for (Shape shape : shapes) {
            sb.append(shape.accept(this)).append("\n");
        }
        return sb.toString();
    }
}
