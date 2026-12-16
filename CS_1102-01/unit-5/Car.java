// Vehicle Subclass
public class Car extends Vehicle {
    private String engineType, engineModel;

    // Setter methods
    public void setEngineType(String type) {
        engineType = type;
    }
    public void setEngineModel(String model) {
        engineType = model;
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
        showDetails(); // From superclass
        System.out.printf(" %s [%s]\n", engineType, engineModel);
    }
}
