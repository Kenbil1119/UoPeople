import java.util.ArrayList;

public class VehicleMain {
    public static void main(String[] args) {
        ArrayList<Vehicle> vehicle = new ArrayList<>();
        vehicle.add(new Car(new Vehicle("Toyota", "Camry", 2020), "2.5L 4-cylinder, petrol",  "A25A-FKS"));
        vehicle.add(new Car(new Vehicle("Tesla", "Model 3", 2022), "Electric", "Permanent Magnet Synchronous Reluctance Motor"));
        vehicle.add(new Car(new Vehicle("Honda", "Civic", 2021), "1.5L 4-cylinder, petrol", "L15B7"));
        vehicle.add(new Car(new Vehicle("Mercedes-Benz", "C300", 2023), "2.0L 4-cylinder, petrol", "M254"));
        vehicle.add(new Car(new Vehicle("BMW", "3 Series", 2025), "2.0L 4-cylinder, petrol", "B48"));
        vehicle.add(new Motorbike(new Vehicle("Honda", "CBR1000RR-R Fireblade", 2020), "999.9cc 4-cylinder, petrol", "CBR1000RR- R", "Sport"));
        vehicle.add(new Motorbike(new Vehicle("Yamaha", "MT-09", 2021), "890cc 3-cylinder, petrol", "CP3", "Naked"));
        vehicle.add(new Motorbike(new Vehicle("Kawasaki", "Ninja ZX-10R", 2022), "998cc 4-cylinder, petrol", "ZX-10R", "Sport"));
        vehicle.add(new Motorbike(new Vehicle("BMW", "R 1300 GS", 2024), "1300cc 2-cylinder, petrol", "R 1300 boxer", "Adventure"));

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
