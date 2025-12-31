package BehavioralPatterns.Strategy.strategies;

public interface PaymentStrategy {
    boolean pay(int amount);

    void collectPaymentDetails();
}
