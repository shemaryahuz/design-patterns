package BehavioralPatterns.Memento.shapes;

import java.awt.*;

public class Dot implements Shape {
    private int x, y;
    private Color color;

    public Dot(int x, int y, Color color) {
        this.x = x;
        this.y = y;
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
    public void draw(Graphics g) {
        System.out.println("Drawing Dot at (" + x + ", " + y + ")");
    }

    @Override
    public Shape clone() {
        return new Dot(x, y, color);
    }
}
