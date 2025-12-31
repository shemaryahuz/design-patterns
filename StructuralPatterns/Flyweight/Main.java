package StructuralPatterns.Flyweight;

import java.awt.*;

import StructuralPatterns.Flyweight.forest.Forest;
import StructuralPatterns.Flyweight.trees.TreeFactory;

public class Main {
    private static final int CANVAS_SIZE = 500;
    private static final int TREE_COUNT = 100000;
    private static final int TREE_TYPES = 3;

    public static void main(String[] args) {
        Forest forest = new Forest();

        plantTrees(forest);
        printStats(forest);
        simulateDrawing(forest);
    }

    private static int random(int min, int max) {
        return min + (int) (Math.random() * ((max - min) + 1));
    }

    private static void plantTrees(Forest forest) {
        for (int i = 0; i < TREE_COUNT / TREE_TYPES; i++) {
            forest.plantTree(random(0, CANVAS_SIZE), random(0, CANVAS_SIZE), "Oak", Color.GREEN, "Oak texture");

            forest.plantTree(random(0, CANVAS_SIZE), random(0, CANVAS_SIZE), "Pine", Color.DARK_GRAY, "Pine texture");

            forest.plantTree(random(0, CANVAS_SIZE), random(0, CANVAS_SIZE), "Birch", Color.LIGHT_GRAY,
                    "Birch texture");
        }
    }

    private static void printStats(Forest forest) {
        System.out.println("Forest stats:");

        System.out.println("Total trees planted: " + forest.getTreeCount());
        System.out.println("Total tree types created: " + TreeFactory.getTreeTypeCount());
        System.out.println("Unique tree types: " + TreeFactory.getTreeTypeCount());

        System.out.println("Memory usage:");
        System.out.println("Without Flyweight: " + forest.getTreeCount() + " tree objects");
        System.out.println("With Flyweight: " + forest.getTreeCount() + "Tree objects + " + TreeFactory.getTreeTypeCount() + " tree type objects");
        
    }

    private static void simulateDrawing(Forest forest) {
        System.out.println("Simulating drawing the forest...");
        forest.draw(new Canvas().getGraphics());
        System.out.println("Drawing completed.");
    }
}
