package BehavioralPatterns.Strategy.strategies;

import java.util.Scanner;

public class PayByPayPal implements PaymentStrategy {
    private String email;
    private String password;
    private boolean signIn;

    @Override
    public void collectPaymentDetails() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter PayPal email: ");
        email = scanner.nextLine();
        System.out.print("Enter PayPal password: ");
        password = scanner.nextLine();
        signIn = verify();
        scanner.close();
    }

    private boolean verify() {
        System.out.println("verifying paypal credentials...");
        // simulates verification
        return email.contains("@") && !password.isEmpty();
    }

    @Override
    public boolean pay(int amount) {
        if (signIn) {
            System.out.println("Paying " + amount + " using Paypal.");
            return true;
        } else {
            System.out.println("PayPal authentication failed.");
            return false;
        }
    }
}
