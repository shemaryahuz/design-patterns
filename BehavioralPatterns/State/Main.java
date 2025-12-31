package BehavioralPatterns.State;

import BehavioralPatterns.State.context.AudioPlayer;

public class Main {
    public static void main(String[] args) {
        AudioPlayer player = new AudioPlayer();
        player.setCurrentTrack("Track 1.mp3");

        System.out.println("== Ready State ==");
        player.clickPlay();

        System.out.println("\n== Playing State ==");
        player.clickNext();
        player.clickPlay();

        System.out.println("\n== Locked State ==");
        player.clickLock();
        player.clickPlay();
        player.clickNext();

        System.out.println("\n== Unlock ==");
        player.clickLock();
        player.clickPlay();
    }
}
