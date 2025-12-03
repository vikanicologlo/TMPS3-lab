package src.utilities;

import src.domain.models.Coffee;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import src.utilities.behaviors.observer.OrderListener;

public class CoffeeLogger implements OrderListener {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public void logOrder(Coffee coffee, double price) {
        String timestamp = LocalDateTime.now().format(formatter);
        System.out.print("\n[LOG " + timestamp + "] Order placed: " + coffee.getName() + " - $" + price);
    }

    @Override
    public void onOrderAdded(Coffee coffee, double price) {
        logOrder(coffee, price);
    }

    @Override
    public void onOrderBrewed(Coffee coffee) {
        String timestamp = LocalDateTime.now().format(formatter);
        System.out.print("\n[LOG " + timestamp + "] Brewed: " + coffee.getName());
    }
}