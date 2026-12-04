
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

// Represents an individual customer order.
class Order {

    private int orderId;
    private double amount;

    public Order(int orderId, double amount) {
        this.orderId = orderId;
        this.amount = amount;
    }

    public int getOrderId() {
        return orderId;
    }

    public double getAmount() {
        return amount;
    }
}

// Shared summary accessed by multiple processing threads.
class OrderSummary {

    private int processedOrders = 0;
    private double totalAmount = 0;

    // Synchronization prevents multiple threads from
    // updating shared summary data at the same time.
    public synchronized void addOrder(Order order) {

        processedOrders++;
        totalAmount += order.getAmount();

        System.out.println(
                Thread.currentThread().getName()
                        + " processed order " + order.getOrderId()
        );
    }

    public synchronized void displaySummary() {

        System.out.println("\n===== FINAL ORDER SUMMARY =====");
        System.out.println("Total processed orders: " + processedOrders);
        System.out.printf("Total order amount: Rs. %.2f%n", totalAmount);
    }
}

// Processes a batch of orders using a separate thread.
class OrderBatchProcessor extends Thread {

    private List<Order> orders;
    private OrderSummary summary;

    public OrderBatchProcessor(
            String name,
            List<Order> orders,
            OrderSummary summary) {

        super(name);
        this.orders = orders;
        this.summary = summary;
    }

    @Override
    public void run() {

        System.out.println(getName() + " started processing orders");

        for (Order order : orders) {
            summary.addOrder(order);
        }

        System.out.println(getName() + " completed processing");
    }
}

// Shared buffer for producer-consumer communication.
class OrderBuffer {

    private Queue<Order> orders = new LinkedList<>();

    private final int CAPACITY = 3;

    private boolean productionFinished = false;

    // Producer adds orders to the shared buffer.
    public synchronized void addOrder(Order order)
            throws InterruptedException {

        // Wait while the buffer is full.
        while (orders.size() == CAPACITY) {

            System.out.println("Buffer full. Producer waiting...");
            wait();
        }

        orders.add(order);

        System.out.println(
                "Producer added order: " + order.getOrderId()
        );

        // Wake up waiting threads after adding an order.
        notifyAll();
    }

    // Consumer removes orders from the shared buffer.
    public synchronized Order getOrder()
            throws InterruptedException {

        // Wait while the buffer is empty and production is ongoing.
        while (orders.isEmpty() && !productionFinished) {

            System.out.println("Buffer empty. Consumer waiting...");
            wait();
        }

        // No more orders will arrive and buffer is empty.
        if (orders.isEmpty() && productionFinished) {
            return null;
        }

        Order order = orders.poll();

        System.out.println(
                "Consumer received order: " + order.getOrderId()
        );

        // Notify producer that space is available.
        notifyAll();

        return order;
    }

    // Inform the consumer that the producer has finished.
    public synchronized void finishProduction() {

        productionFinished = true;

        notifyAll();
    }
}

// Producer thread creates and adds orders.
class OrderProducer extends Thread {

    private OrderBuffer buffer;

    public OrderProducer(OrderBuffer buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {

        try {

            for (int i = 1; i <= 5; i++) {

                Order order = new Order(i, i * 500);

                buffer.addOrder(order);

                Thread.sleep(200);
            }

        } catch (InterruptedException e) {

            System.out.println("Producer interrupted");
            Thread.currentThread().interrupt();

        } finally {

            // Always notify the consumer that production is finished.
            buffer.finishProduction();
        }
    }
}

// Consumer thread processes orders from the shared buffer.
class OrderConsumer extends Thread {

    private OrderBuffer buffer;
    private OrderSummary summary;

    public OrderConsumer(
            OrderBuffer buffer,
            OrderSummary summary) {

        this.buffer = buffer;
        this.summary = summary;
    }

    @Override
    public void run() {

        try {

            while (true) {

                Order order = buffer.getOrder();

                // Null means no more orders are available.
                if (order == null) {
                    break;
                }

                summary.addOrder(order);

                Thread.sleep(300);
            }

        } catch (InterruptedException e) {

            System.out.println("Consumer interrupted");
            Thread.currentThread().interrupt();
        }

        System.out.println("Consumer completed processing");
    }
}

// Invoice task executed by ExecutorService.
class InvoiceTask implements Runnable {

    private int invoiceId;
    private double amount;

    public InvoiceTask(int invoiceId, double amount) {
        this.invoiceId = invoiceId;
        this.amount = amount;
    }

    @Override
    public void run() {

        System.out.println(
                Thread.currentThread().getName()
                        + " generating invoice: " + invoiceId
        );

        try {

            // Simulate invoice generation time.
            Thread.sleep(500);

        } catch (InterruptedException e) {

            System.out.println("Invoice interrupted: " + invoiceId);
            Thread.currentThread().interrupt();
            return;
        }

        System.out.println(
                "Invoice " + invoiceId
                        + " generated successfully. Amount: Rs. "
                        + amount
        );
    }
}

// Main class.
public class OrderThreadManager {

    public static void main(String[] args) {

        OrderSummary summary = new OrderSummary();

        System.out.println("===== BATCH ORDER PROCESSING =====");

        // Create two batches of orders.
        List<Order> batch1 = new ArrayList<>();

        batch1.add(new Order(101, 1000));
        batch1.add(new Order(102, 1500));
        batch1.add(new Order(103, 2000));

        List<Order> batch2 = new ArrayList<>();

        batch2.add(new Order(104, 2500));
        batch2.add(new Order(105, 3000));
        batch2.add(new Order(106, 3500));

        // Create multiple order-processing threads.
        OrderBatchProcessor processor1 =
                new OrderBatchProcessor("Batch-Thread-1", batch1, summary);

        OrderBatchProcessor processor2 =
                new OrderBatchProcessor("Batch-Thread-2", batch2, summary);

        processor1.start();
        processor2.start();

        try {

            // Wait until both batch-processing threads complete.
            processor1.join();
            processor2.join();

        } catch (InterruptedException e) {

            System.out.println("Main thread interrupted");
            Thread.currentThread().interrupt();
            return;
        }

        summary.displaySummary();

        System.out.println("\n===== PRODUCER-CONSUMER PROCESSING =====");

        // Create one shared buffer.
        OrderBuffer buffer = new OrderBuffer();

        // Create producer and consumer threads.
        OrderProducer producer = new OrderProducer(buffer);

        OrderConsumer consumer = new OrderConsumer(buffer, summary);

        // Start producer and consumer concurrently.
        producer.start();
        consumer.start();

        try {

            // Wait for both threads to complete.
            producer.join();
            consumer.join();

        } catch (InterruptedException e) {

            System.out.println("Main thread interrupted");
            producer.interrupt();
            consumer.interrupt();
            Thread.currentThread().interrupt();
            return;
        }

        summary.displaySummary();

        System.out.println("\n===== EXECUTOR SERVICE INVOICES =====");

        // Create a fixed thread pool with two worker threads.
        ExecutorService executor =
                Executors.newFixedThreadPool(2);

        try {

            // Submit invoice tasks to the executor.
            for (int i = 1; i <= 4; i++) {

                executor.execute(
                        new InvoiceTask(i, i * 1000)
                );
            }

        } finally {

            // Stop accepting new tasks.
            executor.shutdown();

            try {

                // Wait for submitted tasks to finish.
                if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {

                    // Force shutdown if tasks do not finish in time.
                    executor.shutdownNow();

                    if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
                        System.out.println("Executor did not terminate");
                    }
                }

            } catch (InterruptedException e) {

                executor.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("\n===== FINAL ORDER SUMMARY =====");

        summary.displaySummary();

        System.out.println("\nAll order and invoice tasks completed!");
    }
}
