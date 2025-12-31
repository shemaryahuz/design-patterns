package StructuralPatterns.Flyweight.trees;

import java.awt.*;

public class TreeType {
    private String name;
    private Color color;
    private String otherTreeData;

    public TreeType(String name, Color color, String otherTreeData) {
        this.name = name;
        this.color = color;
        this.otherTreeData = otherTreeData;
    }

    public String getName() {
        return name;
    }

    public Color getColor() {
        return color;
    }

    public String getOtherTreeData() {
        return otherTreeData;
    }

    public void draw(Graphics g, int x, int y) {
        g.setColor(color);
        g.fillRect(x, y, 10, 10); // Simple representation of a tree
    }
}