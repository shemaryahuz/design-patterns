package BehavioralPatterns.Mediator.components;

import javax.swing.*;

import BehavioralPatterns.Mediator.mediator.Mediator;

import java.awt.event.ActionEvent;

public class Button extends JButton implements Component {
    private Mediator mediator;

    public Button() {
        super("Button");
    }

    @Override
    public void setMediator(Mediator mediator) {
        this.mediator = mediator;
    }

    @Override
    protected void fireActionPerformed(ActionEvent actionEvent) {
        mediator.notify(this, "click");
    }

    @Override
    public String getName() {
        return "Button";
    }
}
