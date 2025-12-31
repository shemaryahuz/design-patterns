package StructuralPatterns.Facade.bitrateReader;

import StructuralPatterns.Facade.videoFile.Codec;
import StructuralPatterns.Facade.videoFile.VideoFile;

public class BitrateReader {
    public static VideoFile read(VideoFile file, Codec codec) {
        System.out.println("BitrateReader: reading file...");
        return file;
    }

    public static VideoFile convert(VideoFile file, Codec codec) {
        System.out.println("BitrateReader: writing file...");
        return file;
    }
}
