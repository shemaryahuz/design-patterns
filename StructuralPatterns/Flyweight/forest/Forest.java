package StructuralPatterns.Flyweight.forest;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import StructuralPatterns.Flyweight.trees.Tree;
import StructuralPatterns.Flyweight.trees.TreeFactory;
import StructuralPatterns.Flyweight.trees.TreeType;

public class Forest {
    private List<Tree> trees = new ArrayList<>();

    public void plantTree(int x, int y, String name, Color color, String otherTreeData) {
        TreeType type = TreeFactory.getTreeType(name, color, otherTreeData);
        Tree tree = new Tree(x, y, type);
        trees.add(tree);
    }

    public void draw(Graphics g) {
        for (Tree tree : trees) {
            tree.draw(g);
        }
    }

    public int getTreeCount() {
        return trees.size();
    }
}
