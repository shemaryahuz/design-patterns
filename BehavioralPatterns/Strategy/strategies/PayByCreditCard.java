package BehavioralPatterns.Strategy.strategies;

import java.util.Scanner;

public class PayByCreditCard implements PaymentStrategy {
    private String cardNumber;
    private String date;
    private String cvv;

    @Override
    public void collectPaymentDetails() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter card number: ");
        cardNumber = scanner.nextLine();
        System.out.println("Enter expiration date (mm/yy): ");
        date = scanner.nextLine();
        System.out.println("Enter CVV: ");
        cvv = scanner.nextLine();
        scanner.close();
    }

    private boolean cardIspresent() {
        boolean hasNumber = cardNumber != null && !cardNumber.isEmpty();
        boolean hasDate = date != null && !date.isEmpty();
        boolean hasCVV = cvv != null && !cvv.isEmpty();

        return hasNumber && hasDate && hasCVV;
    }

    @Override
    public boolean pay(int amount) {
        if (cardIspresent()) {
            System.out.println("Paying " + amount + " using Credit Card.");
            System.out.println("Card number: " + maskCardNumber(cardNumber));
            return true;
        } else {
            System.out.println("Credit card details are missing.");
            return false;
        }
    }

    private String maskCardNumber(String cardNumber) {
        if (cardNumber.length() <= 4) {
            return cardNumber;
        }
        return "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
    }
}
