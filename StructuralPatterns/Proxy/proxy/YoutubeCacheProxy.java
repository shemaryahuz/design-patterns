package StructuralPatterns.Proxy.proxy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import StructuralPatterns.Proxy.media.Video;
import StructuralPatterns.Proxy.service.ThirdPartyYoutubeClass;
import StructuralPatterns.Proxy.service.ThirdPartyYoutubeLib;

public class YoutubeCacheProxy implements ThirdPartyYoutubeLib {
    private ThirdPartyYoutubeLib youtubeService;
    private ArrayList<Video> cachedVideosList;
    private Map<String, Video> cachedVideosMap;
    private boolean needReset;

    public YoutubeCacheProxy() {
        this.youtubeService = new ThirdPartyYoutubeClass();
        this.cachedVideosMap = new HashMap<>();
        this.needReset = false;
    }

    @Override
    public ArrayList<Video> listVideos() {
        if (cachedVideosList == null || needReset) {
            System.out.println("Fetching list of videos from YouTube");
            cachedVideosList = youtubeService.listVideos();
        } else {
            System.out.println("Returning cached list of videos");
        }
        return cachedVideosList;
    }

    @Override
    public Video getVideo(String id) {
        Video video = cachedVideosMap.get(id);
        if (video == null || needReset) {
            System.out.println("Fetching video " + id + " from YouTube");
            video = youtubeService.getVideo(id);
            cachedVideosMap.put(id, video);
        } else {
            System.out.println("Returning cached video " + id);
        }
        return video;
    }

    @Override
    public void downloadVideo(String id) {
        if (!cachedVideosMap.containsKey(id) || needReset) {
            System.out.println("Downloading and caching video " + id + " from YouTube");
            Video video = youtubeService.getVideo(id);
            cachedVideosMap.put(id, video);
        } else {
            System.out.println("Video " + id + " is already cached. No need to download.");
        }
        youtubeService.downloadVideo(id);
    }

    public void resetCache() {
        System.out.println("Resetting cache");
        this.needReset = true;
    }
}
