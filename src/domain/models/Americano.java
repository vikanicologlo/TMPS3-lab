package src.domain.models;

public class Americano extends Coffee {
    private final int mlOfWater;

    public Americano(Intensity intensity, int mlOfWater) {
        super(intensity, "Americano");
        this.mlOfWater = mlOfWater;
        this.basePrice = 2.50;
    }

    @Override
    public void brew() {
        System.out.println("\nMaking " + getName() + "...");
        printCoffeeDetails();
        System.out.println("Price: $" + basePrice);
        System.out.println("Adding " + mlOfWater + " ml of water");
    }
}