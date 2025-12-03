package src.utilities.behaviors.observer;

import src.domain.models.Coffee;

public interface OrderListener {
    void onOrderAdded(Coffee coffee, double price);
    void onOrderBrewed(Coffee coffee);
}

