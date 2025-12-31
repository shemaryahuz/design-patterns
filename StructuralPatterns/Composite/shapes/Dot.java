package StructuralPatterns.Composite.shapes;

import java.awt.*;

public class Dot implements Shape {
    protected int x;
    protected int y;

    public Dot(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public int getX() {
        return x;
    }

    @Override
    public int getY() {
        return y;
    }

    @Override
    public int getWidth() {
        return 0;
    }

    @Override
    public int getHeight() {
        return 0;
    }

    @Override
    public void move(int x, int y) {
        this.x += x;
        this.y += y;
    }

    @Override
    public boolean isInsideBounds(int x, int y) {
        return this.x == x && this.y == y;
    }

    @Override
    public void draw(Graphics graphics) {
        graphics.drawLine(x, y, x, y);
    }
}
