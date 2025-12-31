package BehavioralPatterns.Strategy;

import java.util.Scanner;

import BehavioralPatterns.Strategy.context.Order;
import BehavioralPatterns.Strategy.strategies.PayByCreditCard;
import BehavioralPatterns.Strategy.strategies.PayByPayPal;
import BehavioralPatterns.Strategy.strategies.PaymentStrategy;

public class Main {
    public static void main(String[] args) {
        Order order = new Order();
        order.setTotalCost(100);

        Scanner scanner = new Scanner(System.in);
        System.out.println("Please select a payment method:");
        System.out.println("1 - PayPal");
        System.out.println("2 - Credit Card");

        String choice = scanner.nextLine();
        scanner.close();

        PaymentStrategy strategy;
        switch (choice) {
            case "1":
                strategy = new PayByPayPal();
                break;
            case "2":
                strategy = new PayByCreditCard();
                break;
            default:
                strategy = new PayByPayPal();
                System.out.println("Method not supported. Created PayPal method.");
                break;
        }

        order.processOrder(strategy);

        if (order.isClosed()) {
            System.out.println("Order completed successfuly!");
        }
    }
}
