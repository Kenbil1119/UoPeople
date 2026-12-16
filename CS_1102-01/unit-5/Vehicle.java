// Superclass
public class Vehicle {
    protected final String brand;
    protected final String model;
    protected final int year;

    // Constructor
    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }
    public Vehicle() {
        brand = "";
        model = "";
        year = 0;
    }

    // Display Vehicle details method
    public void showDetails() {
        System.out.printf("%s %s (%d)\n", brand, model, year);
    }
}
