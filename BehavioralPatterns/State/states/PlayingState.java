package BehavioralPatterns.State.states;

import BehavioralPatterns.State.context.AudioPlayer;

public class PlayingState extends State {
    public PlayingState(AudioPlayer player) {
        super(player);
    }

    @Override
    public void clickLock() {
        player.changeState(new LockedState(player));
    }

    @Override
    public void clickPlay() {
        player.stopPlayback();
        player.changeState(new ReadyState(player));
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
