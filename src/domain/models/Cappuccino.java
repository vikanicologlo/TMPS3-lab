package src.domain.models;

public class Cappuccino extends Coffee {
    private final MilkType milk;

    public Cappuccino(Intensity intensity, MilkType milk) {
        super(intensity, "Cappuccino");
        this.milk = milk;
        this.basePrice = 3.50;
    }

    @Override
    public void brew() {
        System.out.println("\nMaking " + getName() + "...");
        printCoffeeDetails();
        System.out.println("Price: $" + basePrice);
        System.out.println("Adding " + milk + " milk");
    }
}