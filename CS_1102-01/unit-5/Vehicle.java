// Superclass
public abstract class Vehicle {
    protected final String brand;
    protected final String model;
    protected final int year;
    
    // Initializer constructor
    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    // Empty constructor
    public Vehicle() {
        brand = "";
        model = "";
        year = 0;
    }

    // Getter methods
    public String getBrand() {
        return brand;
    }
    public String getModel() {
        return model;
    }
    public int getYear() {
        return year;
    }
    
    // Display Vehicle details; interface method
    public abstract void showDetails();
}
