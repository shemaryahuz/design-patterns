package StructuralPatterns.Proxy.service;

import java.util.ArrayList;

import StructuralPatterns.Proxy.media.Video;

public interface ThirdPartyYoutubeLib {
    ArrayList<Video> listVideos();

    Video getVideo(String id);

    void downloadVideo(String id);
}
