package BehavioralPatterns.Mediator.components;

import java.awt.event.KeyEvent;
import javax.swing.*;

import BehavioralPatterns.Mediator.mediator.Mediator;

public class TextBox extends JTextField implements Component {
    private Mediator mediator;

    public TextBox() {
        super();
    }

    @Override
    public void setMediator(Mediator mediator) {
        this.mediator = mediator;
    }

    @Override
    protected void processComponentKeyEvent(KeyEvent keyEvent) {
        mediator.notify(this, "keypress");
    }

    @Override
    public String getName() {
        return "TextBox";
    }
}
