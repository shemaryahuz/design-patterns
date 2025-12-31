package StructuralPatterns.Composite.shapes;

import java.awt.*;

public class Circle extends Dot {
    private int radius;

    public Circle(int x, int y, int radius) {
        super(x, y);
        this.radius = radius;
    }

    @Override
    public int getWidth() {
        return radius * 2;
    }

    @Override
    public int getHeight() {
        return radius * 2;
    }

    @Override
    public void draw(Graphics graphics) {
        graphics.drawOval(x - radius, y - radius, getWidth(), getHeight());
    }

}
