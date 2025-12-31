package BehavioralPatterns.Strategy.context;

import BehavioralPatterns.Strategy.strategies.PaymentStrategy;

public class Order {
    private int totalCost = 0;
    private boolean isClosed = false;

    public void processOrder(PaymentStrategy strategy) {
        strategy.collectPaymentDetails();
        if (strategy.pay(totalCost)) {
            System.out.println("Payment successfull!");
            isClosed = true;
        } else {
            System.out.println("Payment failed. Please try again.");
        }
    }

    public void setTotalCost(int cost) {
        totalCost = cost;
    }

    public int getTotalCost() {
        return totalCost;
    }

    public boolean isClosed() {
        return isClosed;
    }
}
