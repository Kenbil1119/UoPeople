// Vehicle Subclass
public class Motorbike extends Vehicle {
    private String engineType, engineModel, bikeClass;
    private final Vehicle bike;
    
    // Motorbike constructor
    public Motorbike(Vehicle object, String engineType, String engineModel, String bikeClass) {
        bike = object;
        this.engineType = engineType;
        this.engineModel = engineModel;
        this.bikeClass = bikeClass;
    }

    // Getter methods
    public String getEngineType() {
        return engineType;
    }
    public String getEngineModel() {
        return engineModel;
    }
    public String getBikeClass() {
        return bikeClass;
    }

    // Overide superclass method
    public void showDetails() {
        System.out.println("===== Motorbike Details =====");
        bike.showDetails(); // From superclass
        System.out.printf("Engine Type: %s\n", engineType);
        System.out.printf("Engine Model: %s\n", engineModel);
        System.out.printf("Bike Class: %s\n", bikeClass);
    }
}
