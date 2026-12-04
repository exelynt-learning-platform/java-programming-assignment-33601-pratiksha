
// OrderCook extends Thread to perform cooking tasks
// using separate threads.
class OrderCook extends Thread {

    private String orderName;

    // Constructor to initialize the order name.
    public OrderCook(String orderName) {
        this.orderName = orderName;
    }

    // run() contains the cooking steps executed by the thread.
    @Override
    public void run() {

        System.out.println(orderName + ": Cooking started");

        // Simulate different cooking steps.
        for (int i = 1; i <= 3; i++) {

            System.out.println(orderName + ": Cooking step " + i);

            try {
                // Pause for a short time to simulate cooking.
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(orderName + ": Cooking interrupted");
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println(orderName + ": Order completed");
    }
}

public class KitchenThreads {

    public static void main(String[] args) {

        // Main thread starts the kitchen order processing.
        System.out.println("Kitchen is open!");

        // Creating two threads for different food orders.
        OrderCook order1 = new OrderCook("Pizza Order");
        OrderCook order2 = new OrderCook("Burger Order");

        // start() runs each order in a separate thread.
        order1.start();
        order2.start();

        System.out.println("Both orders are being prepared!");
    }
}
