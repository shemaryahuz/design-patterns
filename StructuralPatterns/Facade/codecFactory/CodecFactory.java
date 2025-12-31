package StructuralPatterns.Facade.codecFactory;

import StructuralPatterns.Facade.videoFile.Codec;
import StructuralPatterns.Facade.videoFile.MPE4CompressionCodec;
import StructuralPatterns.Facade.videoFile.OggCompressionCodec;
import StructuralPatterns.Facade.videoFile.VideoFile;

public class CodecFactory {
    public static Codec extract(VideoFile file) {
        String type = file.getCodecType();
        switch (type) {
            case "mp4":
                System.out.println("CodecFactory: extracting mpeg audio...");
                return new MPE4CompressionCodec();
            case "ogg":
                System.out.println("CodecFactory: extracting ogg audio...");
                return new OggCompressionCodec();
            default:
                return null;
        }
    }
}
