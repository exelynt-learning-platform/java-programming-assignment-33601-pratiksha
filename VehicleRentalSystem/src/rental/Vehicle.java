package rental;

public abstract class Vehicle {

    // Encapsulation: private fields
    private int vehicleId;
    private double dailyRate;

    // Constructor
    public Vehicle(int vehicleId, double dailyRate) {
        this.vehicleId = vehicleId;
        this.dailyRate = dailyRate;
    }

    // Getter for vehicleId
    public int getVehicleId() {
        return vehicleId;
    }

    // Setter for vehicleId
    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
    }

    // Getter for dailyRate
    public double getDailyRate() {
        return dailyRate;
    }

    // Setter for dailyRate
    public void setDailyRate(double dailyRate) {
        this.dailyRate = dailyRate;
    }

    // Abstraction: child classes must implement this method
    public abstract double calculateRent(int days);

    // Common method
    public void displayDetails() {
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Daily Rate: " + dailyRate);
    }
}
