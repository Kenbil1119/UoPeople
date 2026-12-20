import java.util.ArrayList;

public class VehicleMain {
    public static void main(String[] args) {
        ArrayList<Vehicle> vehicle = new ArrayList<>();
        vehicle.add(new Car("Toyota", "Camry", 2020, false, true));
        vehicle.add(new Car("Tesla", "Model 3", 2022, false, false));
        vehicle.add(new Car("Honda", "Civic", 2021, false, false));
        vehicle.add(new Car("Mercedes-Benz", "C300", 2023, false, true));
        vehicle.add(new Car("BMW", "3 Series", 2025, false, true));
        vehicle.add(new Motorbike("Honda", "CBR1000RR-R Fireblade", 2020, "Sport"));
        vehicle.add(new Motorbike("Yamaha", "MT-09", 2021, "Naked"));
        vehicle.add(new Motorbike("Kawasaki", "Ninja ZX-10R", 2022, "Sport"));
        vehicle.add(new Motorbike("BMW", "R 1300 GS", 2024, "Adventure"));

        // Print details of all vehicles
        for (Vehicle object : vehicle) {
                object.showDetails();
                System.out.println();
        }

        // Upcasting interface
        Serviceable service = (Car)vehicle.get(0); // Service first vehicle
        service.scheduleService();
        service.completeService();
        System.out.println();
        service = (Motorbike)vehicle.get(vehicle.size() - 1); // Service last vehicle
        service.scheduleService();
        service.completeService();
    }
}
