// Vehicle Subclass
public class Motorbike extends Vehicle {
    private String bikeClass;
    private final Vehicle bike;
    
    // Motorbike constructor
    public Motorbike(Vehicle object, String bikeClass) {
        bike = object;
        this.bikeClass = bikeClass;
    }

    // Getter method
    public String getBikeClass() {
        return bikeClass;
    }

    // Overide superclass method
    public void showDetails() {
        System.out.println("===== Motorbike Details =====");
        bike.showDetails(); // From superclass
        System.out.printf("Bike Class: %s\n", bikeClass);
    }
}
