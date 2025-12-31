package BehavioralPatterns.Mediator.components;

import BehavioralPatterns.Mediator.mediator.Mediator;

public interface Component {
    void setMediator(Mediator mediator);

    String getName();
}
