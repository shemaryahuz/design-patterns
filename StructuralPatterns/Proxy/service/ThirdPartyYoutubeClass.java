package StructuralPatterns.Proxy.service;

import java.util.ArrayList;

import StructuralPatterns.Proxy.media.Video;

public class ThirdPartyYoutubeClass implements ThirdPartyYoutubeLib {

    @Override
    public ArrayList<Video> listVideos() {
        System.out.println("Connecting to YouTube...");
        experienceNetworkLatency();
        System.out.println("Retrieving list of videos...");

        ArrayList<Video> videos = new ArrayList<>();

        videos.add(new Video("video1", "Learn Design Patterns"));
        videos.add(new Video("video2", "Java OOP Course"));
        videos.add(new Video("video3", "Proxy Pattern Tutorial"));

        return videos;
    }

    @Override
    public Video getVideo(String id) {
        System.out.println("Connecting to YouTube...");
        experienceNetworkLatency();
        System.out.println("Retrieving video " + id);

        return new Video(id, "Video Title for " + id);
    }

    @Override
    public void downloadVideo(String id) {
        System.out.println("Connecting to YouTube...");
        experienceNetworkLatency();
        System.out.println("Downloading video " + id);
    }

    private void experienceNetworkLatency() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }
    }
}
