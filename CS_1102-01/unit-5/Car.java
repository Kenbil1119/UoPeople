// Vehicle Subclass
public class Car extends Vehicle {
    private String engineType, engineModel;
    private final Vehicle car;
   
    // Car constructor
    public Car(Vehicle object, String engineType, String engineModel) {
        car = object;
        this.engineType = engineType;
        this.engineModel = engineModel;
    }

    // Setter methods
    public void setEngineType(String type) {
        engineType = type;
    }
    public void setEngineModel(String model) {
        engineModel = model;
    }

    // Getter methods
    public String getEngineType() {
        return engineType;
    }
    public String getEngineModel() {
        return engineModel;
    }

    // Overide superclass method
    public void showDetails() {
        System.out.println("===== Car Details =====");
        car.showDetails(); // From superclass
        System.out.printf("Engine Type: %s\n", engineType);
        System.out.printf("Engine Model: %s\n", engineModel);
    }
}
