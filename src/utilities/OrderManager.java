package src.utilities;

import src.domain.models.Coffee;
import java.util.ArrayList;
import java.util.List;

public class OrderManager {
    private final List<Coffee> orders = new ArrayList<>();

    public void addOrder(Coffee coffee) {
        orders.add(coffee);
    }

    public void printOrdersSummary() {
        System.out.println("\n--- Orders Summary ---");
        double total = 0;
        for (Coffee coffee : orders) {
            System.out.println(coffee.getName() + ": $" + coffee.getPrice());
            total += coffee.getPrice();
        }
        System.out.println("Total: $" + String.format("%.2f", total));
    }
}