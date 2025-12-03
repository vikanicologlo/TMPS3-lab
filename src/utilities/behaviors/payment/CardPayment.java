package src.utilities.behaviors.payment;

public class CardPayment implements PaymentStrategy {
    @Override
    public boolean pay(double amount) {
        System.out.println("Processing CARD payment: $" + String.format("%.2f", amount));
        return true;
    }
}

