package BehavioralPatterns.Mediator.components;

import java.awt.Font;

import javax.swing.*;

import BehavioralPatterns.Mediator.mediator.Mediator;

public class Title extends JLabel implements Component {

    public Title() {
        super("Title");
        setFont(new Font("Arial", Font.BOLD, 16));
    }

    @Override
    public void setMediator(Mediator mediator) {
    }

    @Override
    public String getName() {
        return "Title";
    }
}
