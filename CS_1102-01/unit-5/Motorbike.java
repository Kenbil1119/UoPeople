// Vehicle Subclass
public class Motorbike extends Vehicle implements Serviceable{
    private String bikeClass;
    
    // Motorbike constructor
    public Motorbike(String brand, String model, int year, String bikeClass) {
        super(brand, model, year); // Initialize superclass attributes
        this.bikeClass = bikeClass;
    }

    // Getter method
    public String getBikeClass() {
        return bikeClass;
    }

    @Override
    // Overide superclass method
    public void showDetails() {
        System.out.println("===== Motorbike Details =====");
        System.out.println("Brand: "+brand);
        System.out.println("Model: "+model);
        System.out.println("Year: "+year);
        System.out.println("Class: "+bikeClass);
    }
    
    @Override
    // Define and implement scheduleService() method
    public void scheduleService() {

    }

    @Override
    // Define and implement completeService() method
    public void completeService() {
        
    }
}