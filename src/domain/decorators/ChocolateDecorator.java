package src.domain.decorators;

import src.domain.models.Coffee;

public class ChocolateDecorator extends CoffeeDecorator {
    private final double addonPrice = 0.75;

    public ChocolateDecorator(Coffee coffee) {
        super(coffee, "Chocolate");
    }

    @Override
    public void brew() {
        coffee.brew();
        System.out.println("Adding chocolate (+$" + addonPrice + ")");
    }

    @Override
    public double getPrice() {
        return coffee.getPrice() + addonPrice;
    }
}