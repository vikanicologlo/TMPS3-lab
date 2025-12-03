package src.domain.decorators;

import src.domain.models.Coffee;

public class WhippedCreamDecorator extends CoffeeDecorator {
    private final double addonPrice = 0.55;

    public WhippedCreamDecorator(Coffee coffee) {
        super(coffee, "Whipped Cream");
    }

    @Override
    public void brew() {
        coffee.brew();
        System.out.println("Adding whipped cream (+$" + addonPrice + ")");
    }

    @Override
    public double getPrice() {
        return coffee.getPrice() + addonPrice;
    }
}