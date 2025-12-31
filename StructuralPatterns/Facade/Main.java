package StructuralPatterns.Facade;

import java.io.File;

public class Main {
    public static void main(String[] args) {
        VideoConversionFacade converter = new VideoConversionFacade();

        File mp4Video = converter.convertVideo("funny-cats-video.ogg", "mp4");
        System.out.println("Video converted to " + mp4Video.getName());

        File oggVideo = converter.convertVideo("funny-dogs-video.mp4", "ogg");
        System.out.println("Video converted to " + oggVideo.getName());
    }
}
