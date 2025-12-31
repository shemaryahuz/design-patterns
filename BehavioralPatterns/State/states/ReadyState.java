package BehavioralPatterns.State.states;

import BehavioralPatterns.State.context.AudioPlayer;

public class ReadyState extends State {
    public ReadyState(AudioPlayer player) {
        super(player);
    }

    @Override
    public void clickLock() {
        player.changeState(new LockedState(player));
    }

    @Override
    public void clickPlay() {
        player.startPlayback();
        player.changeState(new PlayingState(player));
    }

    @Override
    public void clickNext() {
        player.nextTrack();
    }

    @Override
    public void clickPrevious() {
        player.previousTrack();
    }
}
