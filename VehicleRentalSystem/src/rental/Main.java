package rental;

public class Main {

    public static void main(String[] args) {

        RentalSystem rentalSystem = new RentalSystem();

        // Creating child class objects
        Car car = new Car(101, 2000);
        Bike bike = new Bike(102, 800);

        // Adding objects to ArrayList
        rentalSystem.addVehicle(car);
        rentalSystem.addVehicle(bike);

        // Display all vehicles
        rentalSystem.displayVehicles();

        // Runtime polymorphism
        Vehicle vehicle1 = car;
        Vehicle vehicle2 = bike;

        System.out.println("\n--- Rental Operations ---");

        // Rent a car
        try {
            car.rent();

            // Trying to rent the same car again
            car.rent();

        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Calculate rent
        try {
            System.out.println(
                    "Car rent for 5 days: "
                            + vehicle1.calculateRent(5)
            );

            // Negative days test
            System.out.println(
                    vehicle2.calculateRent(-2)
            );

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Return car
        try {
            car.returnVehicle();

        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
