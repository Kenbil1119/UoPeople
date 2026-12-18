// Vehicle Subclass
public class Car extends Vehicle {
    private boolean selfDriving, hybrid;
    private final Vehicle car;
   
    // Car constructor
    public Car(Vehicle object, boolean selfDriving, boolean hybrid) {
        car = object;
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

    // Overide superclass method
    public void showDetails() {
        System.out.println("===== Car Details =====");
        car.showDetails(); // From superclass
        System.out.println("Self Driving: "+(selfDriving ? "Yes" : "No"));
        if (car.brand.equals("Tesla")) { // All Tesla vehicles are electric.
            System.out.println("Engine Type: Electric");
        } else {
            System.out.println("Engine Type: "+(hybrid ? "ICE & Electric" : "Internal Combustion Engine (ICE)"));
        }
    }
}
