package BehavioralPatterns.Mediator.components;

import javax.swing.*;

import BehavioralPatterns.Mediator.mediator.Mediator;

import java.awt.event.ItemEvent;

public class Checkbox extends JCheckBox implements Component {
    private Mediator mediator;

    public Checkbox() {
        super("Checkbox");
    }

    @Override
    public void setMediator(Mediator mediator) {
        this.mediator = mediator;
    }

    @Override
    protected void fireItemStateChanged(ItemEvent itemEvent) {
        super.fireItemStateChanged(itemEvent);
        mediator.notify(this, "check");
    }

    @Override
    public String getName() {
        return "Checkbox";
    }
}
