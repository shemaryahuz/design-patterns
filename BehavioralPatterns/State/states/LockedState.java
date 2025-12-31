package BehavioralPatterns.State.states;

import BehavioralPatterns.State.context.AudioPlayer;

public class LockedState extends State {
    public LockedState(AudioPlayer player) {
        super(player);
    }

    @Override
    public void clickLock() {
        if (player.isPlaying()) {
            player.changeState(new PlayingState(player));
        } else {
            player.changeState(new ReadyState(player));
        }
    }

    @Override
    public void clickPlay() {
        System.out.println("Locked - cannat play");
    }

    @Override
    public void clickNext() {
        System.out.println("Locked - cannat go to next track");
    }

    @Override
    public void clickPrevious() {
        System.out.println("Locked - cannat go to previous track");
    }
}
