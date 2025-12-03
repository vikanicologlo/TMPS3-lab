package src.domain.decorators;

import src.domain.models.Coffee;

public class CinnamonDecorator extends CoffeeDecorator {
    private final double addonPrice = 0.50;

    public CinnamonDecorator(Coffee coffee) {
        super(coffee, "Cinnamon");
    }

    @Override
    public void brew() {
        coffee.brew();
        System.out.println("Adding cinnamon (+$" + addonPrice + ")");
    }

    @Override
    public double getPrice() {
        return coffee.getPrice() + addonPrice;
    }
}