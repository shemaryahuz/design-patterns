package StructuralPatterns.Composite.shapes;

import java.awt.*;

public interface Shape {
    int getX();

    int getY();

    int getWidth();

    int getHeight();

    void move(int x, int y);

    boolean isInsideBounds(int x, int y);

    void draw(Graphics graphics);
}
