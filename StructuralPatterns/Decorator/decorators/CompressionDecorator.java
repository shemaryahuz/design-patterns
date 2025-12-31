package StructuralPatterns.Decorator.decorators;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.InflaterInputStream;

import StructuralPatterns.Decorator.components.DataSource;

public class CompressionDecorator extends DataSourceDecorator {

    public CompressionDecorator(DataSource source) {
        super(source);
    }

    @Override
    public void writeData(String data) {
        String compressedData = compress(data);
        System.out.println("Compressing data...");
        super.writeData(compressedData);
    }

    @Override
    public String readData() {
        String data = super.readData();
        System.out.println("Decompressing data...");
        return decompress(data);
    }

    private String compress(String stringData) {
        try {
            byte[] data = stringData.getBytes();
            ByteArrayOutputStream byteStream = new ByteArrayOutputStream(512);
            DeflaterOutputStream deflaterStream = new DeflaterOutputStream(byteStream);
            deflaterStream.write(data);
            deflaterStream.close();
            byteStream.close();
            return Base64.getEncoder().encodeToString(byteStream.toByteArray());
        } catch (IOException e) {
            e.printStackTrace();
            return stringData;
        }
    }

    private String decompress(String stringData) {
        try {
            byte[] data = Base64.getDecoder().decode(stringData);
            ByteArrayInputStream byteStream = new ByteArrayInputStream(data);
            InflaterInputStream inflaterStream = new InflaterInputStream(byteStream);
            ByteArrayOutputStream outStream = new ByteArrayOutputStream(512);

            int b;
            while ((b = inflaterStream.read()) != -1) {
                outStream.write(b);
            }
            inflaterStream.close();
            byteStream.close();
            outStream.close();
            return new String(outStream.toByteArray());
        } catch (IOException e) {
            e.printStackTrace();
            return stringData;
        }
    }
}
