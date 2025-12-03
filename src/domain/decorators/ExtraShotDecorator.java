package src.domain.decorators;

import src.domain.models.Coffee;

public class ExtraShotDecorator extends CoffeeDecorator {
    private final double addonPrice = 0.60;

    public ExtraShotDecorator(Coffee coffee) {
        super(coffee, "Extra Shot");
    }

    @Override
    public void brew() {
        coffee.brew();
        System.out.println("Adding extra espresso shot (+$" + addonPrice + ")");
    }

    @Override
    public double getPrice() {
        return coffee.getPrice() + addonPrice;
    }
}