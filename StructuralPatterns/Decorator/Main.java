package StructuralPatterns.Decorator;

import StructuralPatterns.Decorator.components.DataSource;
import StructuralPatterns.Decorator.components.FileDataSource;
import StructuralPatterns.Decorator.decorators.CompressionDecorator;
import StructuralPatterns.Decorator.decorators.EncryptionDecorator;

public class Main {
    public static void main(String[] args) {
        String testData = "Name, Salary\nJohn Doe, 50000\nJane Smith, 60000";

        DataSource fileDataSource = new FileDataSource("employees.txt");
        DataSource encryptedDataSource = new EncryptionDecorator(new FileDataSource("employees_encrypted.txt"));
        DataSource compressedAndEncryptedDataSource = new CompressionDecorator(
                new EncryptionDecorator(new FileDataSource("employees_compressed_encrypted.txt")));

        System.out.println("=== Simple File Data Source ===");
        fileDataSource.writeData(testData);
        System.out.println("Read data: " + fileDataSource.readData());

        System.out.println("\n=== Encrypted File Data Source ===");
        encryptedDataSource.writeData(testData);
        System.out.println("Read data: " + encryptedDataSource.readData());

        System.out.println("\n=== Compressed and Encrypted File Data Source ===");
        compressedAndEncryptedDataSource.writeData(testData);
        System.out.println("Read data: " + compressedAndEncryptedDataSource.readData());
    }
}
