package BehavioralPatterns.Memento.editor;

import java.util.ArrayList;
import java.util.List;

import BehavioralPatterns.Memento.shapes.Shape;

public class Editor {
    private List<Shape> shapes = new ArrayList<>();
    private String text = "";

    public void addShape(Shape shape) {
        shapes.add(shape);
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public List<Shape> getShapes() {
        return shapes;
    }

    public void draw() {
        System.out.println("=== Drawing Editor Content ===");
        System.out.println("Text: " + text);
        System.out.println("Shapes:");
        for (Shape shape : shapes) {
            shape.draw(null);
        }
    }

    // Create memento
    public Snapshot createSnapshot() {
        return new Snapshot(this, new ArrayList<>(shapes), text);
    }

    // Restore from memento
    public void restore(Snapshot snapshot) {
        this.shapes = snapshot.getShapes();
        this.text = snapshot.getText();
    }

    // Memento class (nested for encapsulation)
    public static class Snapshot {
        private Editor editor;
        private List<Shape> shapes;
        private String text;

        private Snapshot(Editor editor, List<Shape> shapes, String text) {
            this.editor = editor;
            this.shapes = new ArrayList<>();
            // Deep copy of shapes
            for (Shape shape : shapes) {
                this.shapes.add(shape.clone());
            }
            this.text = text;
        }

        public List<Shape> getShapes() {
            return new ArrayList<>(shapes);
        }

        public String getText() {
            return text;
        }

        public void restore() {
            editor.restore(this);
        }
    }
}
