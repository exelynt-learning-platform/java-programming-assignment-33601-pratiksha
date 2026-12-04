
// Runnable interface defines a task that can be executed by a thread.
class PaymentTask implements Runnable {

    private String paymentId;
    private double amount;

    // Constructor to initialize payment details.
    public PaymentTask(String paymentId, double amount) {
        this.paymentId = paymentId;
        this.amount = amount;
    }

    // run() contains the payment processing logic.
    @Override
    public void run() {

        System.out.println(paymentId + ": Payment started");
        System.out.println("Processing amount: Rs. " + amount);

        try {
            // Simulate payment processing time.
            Thread.sleep(1000);

        } catch (InterruptedException e) {
            System.out.println(paymentId + ": Payment interrupted");

            // Restore the interrupted status.
            Thread.currentThread().interrupt();
            return;
        }

        System.out.println(paymentId + ": Payment successful");
        System.out.println("Processed by thread: "
                + Thread.currentThread().getName());
    }
}

public class PaymentRunnable {

    public static void main(String[] args) {

        // Create three independent payment tasks.
        PaymentTask payment1 = new PaymentTask("PAY101", 1500);
        PaymentTask payment2 = new PaymentTask("PAY102", 2500);
        PaymentTask payment3 = new PaymentTask("PAY103", 3500);

        // Pass Runnable tasks to Thread objects.
        Thread thread1 = new Thread(payment1, "PaymentThread-1");
        Thread thread2 = new Thread(payment2, "PaymentThread-2");
        Thread thread3 = new Thread(payment3, "PaymentThread-3");

        // Start all three payment threads concurrently.
        thread1.start();
        thread2.start();
        thread3.start();

        System.out.println("All payment requests submitted!");
    }
}
