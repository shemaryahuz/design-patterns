package StructuralPatterns.Facade.audioMixer;

import StructuralPatterns.Facade.videoFile.VideoFile;

public class AudioMixer {
    public VideoFile fix(VideoFile file) {
        System.out.println("AudioMixer: fixing audio...");
        return new VideoFile("tmp");
    }
}
