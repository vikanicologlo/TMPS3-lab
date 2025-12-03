package src.domain.models;

public class PumpkinSpiceLatte extends Coffee {
    private final MilkType milk;

    public PumpkinSpiceLatte(Intensity intensity, MilkType milk) {
        super(intensity, "Pumpkin Spice Latte");
        this.milk = milk;
        this.basePrice = 4.50;
    }

    @Override
    public void brew() {
        System.out.println("\nMaking " + getName() + "...");
        printCoffeeDetails();
        System.out.println("Price: $" + basePrice);
        System.out.println("Adding " + milk + " milk and pumpkin spice");
    }
}