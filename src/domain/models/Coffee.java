package src.domain.models;

public abstract class Coffee {
    private final Intensity intensity;
    private final String name;
    protected double basePrice;

    protected Coffee(Intensity intensity, String name) {
        this.intensity = intensity;
        this.name = name;
        this.basePrice = 0.0;
    }

    public Intensity getIntensity() { return intensity; }
    public String getName() { return name; }
    public double getPrice() { return basePrice; }


    protected void printCoffeeDetails() {
        System.out.println("Intensity: " + intensity);
    }

    public abstract void brew();
}