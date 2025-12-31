package StructuralPatterns.Proxy;

import java.util.ArrayList;

import StructuralPatterns.Proxy.media.Video;
import StructuralPatterns.Proxy.proxy.YoutubeCacheProxy;
import StructuralPatterns.Proxy.service.ThirdPartyYoutubeClass;
import StructuralPatterns.Proxy.service.ThirdPartyYoutubeLib;

public class Main {
    public static void main(String[] args) {
        System.out.println("Testing YouTube Service:");
        ThirdPartyYoutubeLib youtubeService = new ThirdPartyYoutubeClass();
        testService(youtubeService);

        System.out.println("\nTesting YouTube Proxy Service:");
        ThirdPartyYoutubeLib youtubeProxy = new YoutubeCacheProxy();
        testService(youtubeProxy);
    }

    private static void testService(ThirdPartyYoutubeLib service) {
        long startTime = System.currentTimeMillis();

        System.out.println("First video list fetch:");
        ArrayList<Video> videos = service.listVideos();
        System.out.println("Videos: " + videos.size());

        System.out.println("\nSecond video list fetch:");
        videos = service.listVideos();
        System.out.println("Videos: " + videos.size());

        System.out.println("\nFirst video fetch (video1):");
        Video video = service.getVideo("video1");
        System.out.println("Video title: " + video.getTitle());

        long endTime = System.currentTimeMillis();
        System.out.println("\nTotal time: " + (endTime - startTime) + "ms");
    }
}
