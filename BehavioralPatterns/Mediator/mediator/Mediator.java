package BehavioralPatterns.Mediator.mediator;

import BehavioralPatterns.Mediator.components.Component;

public interface Mediator {
    void notify(Component sender, String event);
}
