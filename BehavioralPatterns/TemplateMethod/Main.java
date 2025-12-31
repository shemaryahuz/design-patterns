package BehavioralPatterns.TemplateMethod;

import java.util.Scanner;

import BehavioralPatterns.TemplateMethod.network.Facebook;
import BehavioralPatterns.TemplateMethod.network.Network;
import BehavioralPatterns.TemplateMethod.network.Twitter;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Input username: ");
        String username = scanner.nextLine();
        System.out.println("Input password: ");
        String password = scanner.nextLine();

        System.out.println("\nChoose social network for posting message:");
        System.out.println("1 - Facebook");
        System.out.println("2 - Twitter");
        String choice = scanner.nextLine();

        Network network;

        switch (choice) {
            case "1":
                network = new Facebook(username, password);
                break;
            case "2":
                network = new Twitter(username, password);
                break;
            default:
                network = new Facebook(username, password);
                break;
        }

        System.out.println("Input message: ");
        String message = scanner.nextLine();

        network.post(message);

        scanner.close();
    }
}
