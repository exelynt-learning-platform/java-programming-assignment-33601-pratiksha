package rental;

public class Bike extends Vehicle implements Rentable {

    private boolean rented;

    public Bike(int vehicleId, double dailyRate) {

        // Inheritance: calling parent constructor
        super(vehicleId, dailyRate);

        this.rented = false;
    }

    // Method overriding
    @Override
    public double calculateRent(int days) {

        if (days < 0) {
            throw new IllegalArgumentException(
                    "Days cannot be negative."
            );
        }

        // Calling parent class getter using super
        return super.getDailyRate() * days;
    }

    // Interface implementation
    @Override
    public void rent() {

        if (rented) {
            throw new IllegalStateException(
                    "Bike is already rented."
            );
        }

        rented = true;
        System.out.println("Bike rented successfully.");
    }

    @Override
    public void returnVehicle() {

        if (!rented) {
            throw new IllegalStateException(
                    "Bike is not currently rented."
            );
        }

        rented = false;
        System.out.println("Bike returned successfully.");
    }

    public boolean isRented() {
        return rented;
    }
}

