package StructuralPatterns.Flyweight.trees;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class TreeFactory {
    private static final Map<String, TreeType> treeTypes = new HashMap<>();

    public static TreeType getTreeType(String name, Color color, String otherTreeData) {
        String key = name + "-" + color + "-" + otherTreeData;

        TreeType result = treeTypes.get(key);

        if (result == null) {
            result = new TreeType(name, color, otherTreeData);
            treeTypes.put(key, result);
            System.out.println("Creating new TreeType: " + name);
        } else {
            System.out.println("Reusing existing TreeType: " + name);
        }

        return result;
    }

    public static int getTreeTypeCount() {
        return treeTypes.size();
    }

}
