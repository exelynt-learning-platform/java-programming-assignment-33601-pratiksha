
interface PaymentGateway {

    // Abstract method - implemented by child classes
    void makePayment(double amount);

    // Default method - provides implementation inside interface
    default void printReceipt(double amount) {
        System.out.println("----- Payment Receipt -----");
        System.out.println("Payment Amount: Rs. " + amount);
        System.out.println("Payment Status: Successful");
        System.out.println("---------------------------");
    }

    // Static method - belongs to the interface itself
    static boolean validateAmount(double amount) {
        return amount > 0;
    }
}

// UpiGateway implements PaymentGateway
class UpiGateway implements PaymentGateway {

    @Override
    public void makePayment(double amount) {

        if (PaymentGateway.validateAmount(amount)) {
            System.out.println("Processing UPI Payment...");
            System.out.println("Payment of Rs. " + amount
                    + " completed successfully.");
        } else {
            System.out.println("Invalid payment amount!");
        }
    }
}

public class PaymentInterfaceDemo {

    public static void main(String[] args) {

        // Create UPI gateway object
        UpiGateway upi = new UpiGateway();

        double amount = 1500.0;

        // Call static method using interface name
        boolean isValid = PaymentGateway.validateAmount(amount);

        if (isValid) {

            // Call implemented abstract method
            upi.makePayment(amount);

            // Call default method using object
            upi.printReceipt(amount);

        } else {
            System.out.println("Payment amount is invalid.");
        }
    }
}
