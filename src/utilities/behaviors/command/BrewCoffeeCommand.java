package src.utilities.behaviors.command;

import src.domain.models.Coffee;

public class BrewCoffeeCommand implements OrderCommand {
    private final Coffee coffee;

    public BrewCoffeeCommand(Coffee coffee) {
        this.coffee = coffee;
    }

    @Override
    public void execute() {
        coffee.brew();
    }
}

