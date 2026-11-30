package rental;

import java.util.ArrayList;

public class RentalSystem {

    // ArrayList stores multiple Vehicle objects
    private ArrayList<Vehicle> vehicles = new ArrayList<>();

    public void addVehicle(Vehicle vehicle){
            vehicles.add(vehicle);
    }

    public void displayVehicles() {

        System.out.println("\n--- Available Vehicles ---");

        // Runtime polymorphism:
        // Vehicle reference holds Car and Bike objects
        for (Vehicle vehicle : vehicles) {

            vehicle.displayDetails();

            System.out.println(
                    "Rent for 3 days: "
                            + vehicle.calculateRent(3)
            );

            System.out.println("------------------");
        }
    }

}
