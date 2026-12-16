// Vehicle Subclass
public class Motorbike extends Vehicle {
    private String engineType, engineModel, bikeClass;

    // Setter methods
    public void setEngineType(String type) {
        engineType = type;
    }
    public void setEngineModel(String model) {
        engineType = model;
    }
    public void setBikeClass(String bikeClass)
    {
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
        System.out.print(bikeClass+": "+getBrand()+" "+getModel());
        System.out.printf("%s [%s]\n", engineType, engineModel);
    }
}
