import java.util.ArrayList;

public class VehicleMain {
    public static void main(String[] args) {
        ArrayList<Vehicle> vehicle = new ArrayList<>();
        vehicle.add(new Car(new Vehicle("Toyota", "Camry", 2020), false,  true));
        vehicle.add(new Car(new Vehicle("Tesla", "Model 3", 2022), false, false));
        vehicle.add(new Car(new Vehicle("Honda", "Civic", 2021), false, false));
        vehicle.add(new Car(new Vehicle("Mercedes-Benz", "C300", 2023), false, true));
        vehicle.add(new Car(new Vehicle("BMW", "3 Series", 2025), false, true));
        vehicle.add(new Motorbike(new Vehicle("Honda", "CBR1000RR-R Fireblade", 2020), "Sport"));
        vehicle.add(new Motorbike(new Vehicle("Yamaha", "MT-09", 2021), "Naked"));
        vehicle.add(new Motorbike(new Vehicle("Kawasaki", "Ninja ZX-10R", 2022), "Sport"));
        vehicle.add(new Motorbike(new Vehicle("BMW", "R 1300 GS", 2024), "Adventure"));

        // Print details of all vehicles
        // Print details of all cars
        for (Vehicle car : vehicle.subList(0, 5)) {
            car.showDetails();
            System.out.println();
        }
        // Print details of all motorbikes
        for (Vehicle bike : vehicle.subList(5, 9)) {
            bike.showDetails();
            System.out.println();
        }
    }
}
