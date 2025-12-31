package StructuralPatterns.Decorator.decorators;

import java.util.Base64;

import StructuralPatterns.Decorator.components.DataSource;

public class EncryptionDecorator extends DataSourceDecorator {
    public EncryptionDecorator(DataSource source) {
        super(source);
    }

    @Override
    public void writeData(String data) {
        String encryptedData = encode(data);
        System.out.println("Encrypting data...");
        super.writeData(encryptedData);
    }

    @Override
    public String readData() {
        String data = super.readData();
        System.out.println("Decrypting data...");
        return decode(data);
    }

    private String encode(String data) {
        byte[] result = data.getBytes();
        for (int i = 0; i < result.length; i++) {
            result[i] += 1;
        }
        return Base64.getEncoder().encodeToString(result);
    }

    private String decode(String data) {
        byte[] result = Base64.getDecoder().decode(data);
        for (int i = 0; i < result.length; i++) {
            result[i] -= 1;
        }
        return Base64.getEncoder().encodeToString(result);
    }
}
