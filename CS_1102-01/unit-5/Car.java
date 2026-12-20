// Vehicle Subclass
public class Car extends Vehicle implements Serviceable{
    private boolean selfDriving, hybrid;
   
    // Constructor
    public Car(String brand, String model, int year, boolean selfDriving, boolean hybrid) {
        super(brand, model, year); // Initialize superclass attributes
        this.selfDriving = selfDriving;
        this.hybrid = hybrid;
    }

    // Setter methods
    public void setSelfDriving(boolean to) {
        selfDriving = to;
    }
    public void setEngineType(boolean toHybrid) {
        hybrid = toHybrid;
    }

    // Getter methods
    public boolean getSelfDriving() {
        return selfDriving;
    }
    public boolean getEngineType() {
        return hybrid;
    }

    @Override
    // Overide superclass method
    public void showDetails() {
        System.out.println("===== Car Details =====");
        System.out.println("Brand: "+brand);
        System.out.println("Model: "+model);
        System.out.println("Year: "+year);
        System.out.println("Special feature [self Driving]: "+(selfDriving ? "Yes" : "No"));
        if (super.brand.equals("Tesla")) { // All Tesla vehicles are electric.
            System.out.println("Engine Type: Electric");
        } else {
            System.out.println("Engine Type: "+(hybrid ? "ICE & Electric" : "Internal Combustion Engine (ICE)"));
        }
    }
    
    // Implement scheduleService() method
    @Override
    public void scheduleService() {
        System.out.println("Car Maintainance Service Scheduled For:");
        showDetails();
    }

    // Implement completeService() method
    @Override
    public void completeService() {
        System.out.println("Car Maintenance Service Completed!");
    }
}
