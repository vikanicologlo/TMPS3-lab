package src.utilities.behaviors.observer;

import src.domain.models.Coffee;
import java.util.ArrayList;
import java.util.List;

public class OrderEventPublisher {
    private final List<OrderListener> listeners = new ArrayList<>();

    public void subscribe(OrderListener listener) {
        listeners.add(listener);
    }

    public void unsubscribe(OrderListener listener) {
        listeners.remove(listener);
    }

    public void notifyOrderAdded(Coffee coffee, double price) {
        for (OrderListener l : listeners) {
            l.onOrderAdded(coffee, price);
        }
    }

    public void notifyOrderBrewed(Coffee coffee) {
        for (OrderListener l : listeners) {
            l.onOrderBrewed(coffee);
        }
    }
}
