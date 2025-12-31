package StructuralPatterns.Facade;

import java.io.File;

import StructuralPatterns.Facade.audioMixer.AudioMixer;
import StructuralPatterns.Facade.bitrateReader.BitrateReader;
import StructuralPatterns.Facade.codecFactory.CodecFactory;
import StructuralPatterns.Facade.videoFile.Codec;
import StructuralPatterns.Facade.videoFile.MPE4CompressionCodec;
import StructuralPatterns.Facade.videoFile.OggCompressionCodec;
import StructuralPatterns.Facade.videoFile.VideoFile;

public class VideoConversionFacade {
    public File convertVideo(String fileName, String format) {
        System.out.println("VideoConversionFacade: conversion started.");

        VideoFile file = new VideoFile(fileName);
        Codec sourceCodec = CodecFactory.extract(file);

        Codec destinationCodec;
        switch (format) {
            case "mp4":
                destinationCodec = new MPE4CompressionCodec();
                break;
            case "oog":
                destinationCodec = new OggCompressionCodec();
                break;
            default:
                destinationCodec = sourceCodec;
                break;
        }

        VideoFile buffer = BitrateReader.read(file, sourceCodec);
        VideoFile intermediateResult = BitrateReader.convert(buffer, destinationCodec);

        VideoFile result = (new AudioMixer()).fix(intermediateResult);

        System.out.println("VideoConversionFacade: conversion completed.");
        return new File(result.getName());
    }
}
