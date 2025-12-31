package BehavioralPatterns.Memento;

import java.awt.*;

import BehavioralPatterns.Memento.editor.Editor;
import BehavioralPatterns.Memento.history.History;
import BehavioralPatterns.Memento.shapes.Dot;
import BehavioralPatterns.Memento.shapes.Circle;
import BehavioralPatterns.Memento.shapes.Rectangle;
import BehavioralPatterns.Memento.shapes.CompoundShape;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Memento Pattern Demo ===\n");

        Editor editor = new Editor();
        History history = new History();

        // State 1: Add a circle
        System.out.println("--- State 1: Adding circle ---");
        editor.setText("Initial text");
        editor.addShape(new Circle(10, 10, 5, Color.RED));
        editor.draw();
        history.push(editor.createSnapshot());

        // State 2: Add a rectangle
        System.out.println("\n--- State 2: Adding rectangle ---");
        editor.setText("Modified text");
        editor.addShape(new Rectangle(20, 20, 30, 40, Color.BLUE));
        editor.draw();
        history.push(editor.createSnapshot());

        // State 3: Add a dot
        System.out.println("\n--- State 3: Adding dot ---");
        editor.setText("More text");
        editor.addShape(new Dot(50, 50, Color.GREEN));
        editor.draw();
        history.push(editor.createSnapshot());

        // State 4: Add compound shape
        System.out.println("\n--- State 4: Adding compound shape ---");
        CompoundShape compound = new CompoundShape();
        compound.add(new Circle(100, 100, 10, Color.YELLOW));
        compound.add(new Rectangle(110, 110, 20, 20, Color.ORANGE));
        editor.addShape(compound);
        editor.setText("Final text");
        editor.draw();

        // Undo operations
        System.out.println("\n--- Undo to State 3 ---");
        Editor.Snapshot snapshot = history.pop();
        if (snapshot != null) {
            snapshot.restore();
            editor.draw();
        }

        System.out.println("\n--- Undo to State 2 ---");
        snapshot = history.pop();
        if (snapshot != null) {
            snapshot.restore();
            editor.draw();
        }

        System.out.println("\n--- Undo to State 1 ---");
        snapshot = history.pop();
        if (snapshot != null) {
            snapshot.restore();
            editor.draw();
        }

        System.out.println("\n--- Try to undo again (no more history) ---");
        snapshot = history.pop();
        if (snapshot != null) {
            snapshot.restore();
            editor.draw();
        }

        System.out.println("\nHistory size: " + history.size());
    }

}
