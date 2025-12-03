package src.domain.decorators;

import src.domain.models.Coffee;

public abstract class CoffeeDecorator extends Coffee {
    protected Coffee coffee;

    public CoffeeDecorator(Coffee coffee, String decoratorName) {
        super(coffee.getIntensity(), coffee.getName() + " with " + decoratorName);
        this.coffee = coffee;
    }


    @Override
    public double getPrice() {
        return coffee.getPrice();
    }
}
