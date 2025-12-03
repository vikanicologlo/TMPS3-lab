package src.utilities.behaviors.payment;

public class CashPayment implements PaymentStrategy {
    @Override
    public boolean pay(double amount) {
        System.out.println("Processing CASH payment: $" + String.format("%.2f", amount));
        return true;
    }
}

