package BehavioralPatterns.Memento.shapes;

import java.awt.*;

public class Rectangle implements Shape {
    private int x, y;
    private int width, height;
    private Color color;

    public Rectangle(int x, int y, int width, int height, Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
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
        return width;
    }

    @Override
    public int getHeight() {
        return height;
    }

    @Override
    public void move(int x, int y) {
        this.x += x;
        this.y += y;
    }

    @Override
    public void draw(Graphics g) {
        System.out.println("Drawing Rectangle at (" + x + ", " + y +
                ") with width " + width + " and height " + height);
    }

    @Override
    public Shape clone() {
        return new Rectangle(x, y, width, height, color);
    }
}
