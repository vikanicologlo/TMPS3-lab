package src.utilities.behaviors.command;

import src.domain.models.Coffee;
import src.utilities.OrderManager;

public class AddOrderCommand implements OrderCommand {
    private final OrderManager manager;
    private final Coffee coffee;

    public AddOrderCommand(OrderManager manager, Coffee coffee) {
        this.manager = manager;
        this.coffee = coffee;
    }

    @Override
    public void execute() {
        manager.addOrder(coffee);
    }
}

