package src.utilities;

import src.domain.adapters.LegacyPriceProviderImpl;
import src.domain.adapters.PriceAdapter;
import src.domain.models.Coffee;
import src.utilities.behaviors.payment.PaymentStrategy;
import src.utilities.behaviors.payment.CardPayment;
import src.utilities.behaviors.payment.CashPayment;

public class PaymentProcessor {
    private final PriceAdapter priceAdapter;
    private PaymentStrategy strategy;

    public PaymentProcessor() {
        // Adapter Pattern: интеграция legacy-системы расчета цены
        this.priceAdapter = new PriceAdapter(new LegacyPriceProviderImpl());
        // Strategy по умолчанию
        this.strategy = new CashPayment();
    }

    public void chooseStrategy(ConsoleUI ui) {
        int choice = ui.askPaymentMethod(); // 1 - Card, 2 - Cash
        if (choice == 1) {
            this.strategy = new CardPayment();
        } else {
            this.strategy = new CashPayment();
        }
    }

    public boolean processPayment(double amount, ConsoleUI ui) {
        System.out.println("\n--- Payment Processing ---");
        System.out.println("Amount due: $" + String.format("%.2f", amount));

        // Выбор стратегии оплаты
        chooseStrategy(ui);

        while (true) {
            if (ui.askYesNo("Proceed with payment?")) {
                boolean ok = strategy.pay(amount);
                if (ok) {
                    System.out.println("✓ Payment accepted! Thank you.");
                    return true;
                }
            } else {
                if (ui.askYesNo("Cancel order?")) {
                    System.out.println("Order cancelled.");
                    return false;
                }
            }
        }
    }

    /**
     * Дополнительный метод, демонстрирующий использование Adapter Pattern
     * Преобразует цену кофе через legacy-систему
     */
    public double adaptCoffeePrice(Coffee coffee) {
        // Используем Adapter Pattern для преобразования цены
        return priceAdapter.adaptPrice(coffee);
    }
}