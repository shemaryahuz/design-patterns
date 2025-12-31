package BehavioralPatterns.State.context;

import BehavioralPatterns.State.states.State;
import BehavioralPatterns.State.states.ReadyState;
import BehavioralPatterns.State.ui.UI;

public class AudioPlayer {
    private State state;
    private UI ui;
    private boolean playing = false;
    private String currentTrack = "";

    public AudioPlayer() {
        state = new ReadyState(this);
        ui = new UI();
        ui.lockButton.onClick(this::clickLock);
        ui.playButton.onClick(this::clickPlay);
        ui.nextButton.onClick(this::clickNext);
        ui.prevButton.onClick(this::clickPrevious);
    }

    public void changeState(State state) {
        this.state = state;
    }

    public State getState() {
        return state;
    }

    public UI getUI() {
        return ui;
    }

    public void setPlaying(boolean playing) {
        this.playing = playing;
    }

    public boolean isPlaying() {
        return playing;
    }

    public String getCurrentTrack() {
        return currentTrack;
    }

    public void setCurrentTrack(String track) {
        currentTrack = track;
    }

    public void clickLock() {
        state.clickLock();
    }

    public void clickPlay() {
        state.clickPlay();
    }

    public void clickNext() {
        state.clickNext();
    }

    public void clickPrevious() {
        state.clickPrevious();
    }

    public void startPlayback() {
        System.out.println("Playing: " + currentTrack);
        playing = true;
    }

    public void stopPlayback() {
        System.out.println("Stopped");
        playing = false;
    }

    public void nextTrack() {
        System.out.println("Next track");
    }

    public void previousTrack() {
        System.out.println("Previous track");
    }

    public void fastForward(int time) {
        System.out.println("Fast forward: " + time + " seconds");
    }

    public void rewind(int time) {
        System.out.println("Rewind: " + time + " seconds");
    }
}
