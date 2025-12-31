package BehavioralPatterns.Mediator;

import BehavioralPatterns.Mediator.mediator.AuthenticationDialog;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Mediator Pattern ===");
        System.out.println("Authentication Dialog opened.");
        System.out.println("Try the following:");
        System.out.println("1. Type 'login' in the text field");
        System.out.println("2. Check/uncheck the login and register checkboxes");
        System.out.println("3. Fill in the form fields");
        System.out.println("4. Click OK or Cancel buttons");
        System.out.println();

        new AuthenticationDialog();
    }
}
