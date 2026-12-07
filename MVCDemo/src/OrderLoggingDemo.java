
import java.util.logging.Logger;
import java.util.logging.Level;
import java.util.logging.ConsoleHandler;
import java.util.logging.SimpleFormatter;

public class OrderLoggingDemo {

    // Create a logger for this class.
    private static final Logger logger =
            Logger.getLogger(OrderLoggingDemo.class.getName());

    public static void main(String[] args) {

        // Configure logger to display FINE, INFO and SEVERE messages.
        logger.setUseParentHandlers(false);

        ConsoleHandler handler = new ConsoleHandler();
        handler.setLevel(Level.FINE);
        handler.setFormatter(new SimpleFormatter());

        logger.addHandler(handler);
        logger.setLevel(Level.FINE);

        // Log service startup.
        logger.info("Order Processing Service started.");

        // Process first order.
        processOrder(101);

        // Process second order.
        processOrder(102);

        // Process third order.
        processOrder(103);

        // Simulate an application failure.
        try {
            logger.fine("Simulating an order processing failure.");

            throw new RuntimeException("Payment processing failed!");

        } catch (RuntimeException e) {

            // Log failure with SEVERE level.
            logger.log(Level.SEVERE,
                    "Failed to process order 104.", e);
        }

        // Log service completion.
        logger.info("Order Processing Service stopped.");
    }

    // Method to process individual orders.
    public static void processOrder(int orderId) {

        // Detailed debugging message.
        logger.fine("Starting processing for order: " + orderId);

        // Process order successfully.
        logger.info("Order " + orderId + " processed successfully.");

        logger.fine("Completed processing for order: " + orderId);
    }
}
