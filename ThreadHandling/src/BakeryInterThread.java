
import java.util.LinkedList;
import java.util.Queue;

// Shared tray used by the Baker and Seller threads.
class CakeTray {

    private Queue<String> cakes = new LinkedList<>();

    // Maximum number of cakes the tray can hold.
    private final int CAPACITY = 3;

    // Synchronized method for producing cakes.
    public synchronized void produceCake(String cakeName)
            throws InterruptedException {

        // Wait while the tray is full.
        while (cakes.size() == CAPACITY) {

            System.out.println("Tray is full. Baker is waiting...");

            // Releases the lock and waits for notification.
            wait();
        }

        // Add a cake to the tray.
        cakes.add(cakeName);

        System.out.println("Baker produced: " + cakeName);
        System.out.println("Cakes in tray: " + cakes.size());

        // Notify waiting threads that tray contents changed.
        notifyAll();
    }

    // Synchronized method for consuming cakes.
    public synchronized void consumeCake()
            throws InterruptedException {

        // Wait while the tray is empty.
        while (cakes.isEmpty()) {

            System.out.println("Tray is empty. Seller is waiting...");

            // Releases the lock and waits for notification.
            wait();
        }

        // Remove a cake from the tray.
        String cake = cakes.poll();

        System.out.println("Seller sold: " + cake);
        System.out.println("Cakes remaining: " + cakes.size());

        // Notify waiting threads that tray contents changed.
        notifyAll();
    }
}

// Baker thread produces cakes.
class Baker extends Thread {

    private CakeTray tray;

    public Baker(CakeTray tray) {
        this.tray = tray;
    }

    @Override
    public void run() {

        try {
            // Produce five cakes.
            for (int i = 1; i <= 5; i++) {

                tray.produceCake("Cake-" + i);

                // Simulate baking time.
                Thread.sleep(500);
            }

        } catch (InterruptedException e) {

            System.out.println("Baker interrupted");
            Thread.currentThread().interrupt();
        }
    }
}

// Seller thread consumes cakes.
class Seller extends Thread {

    private CakeTray tray;

    public Seller(CakeTray tray) {
        this.tray = tray;
    }

    @Override
    public void run() {

        try {
            // Sell five cakes.
            for (int i = 1; i <= 5; i++) {

                tray.consumeCake();

                // Simulate selling time.
                Thread.sleep(800);
            }

        } catch (InterruptedException e) {

            System.out.println("Seller interrupted");
            Thread.currentThread().interrupt();
        }
    }
}

public class BakeryInterThread {

    public static void main(String[] args) {

        // Create one shared tray for both threads.
        CakeTray tray = new CakeTray();

        // Create Baker and Seller threads.
        Baker baker = new Baker(tray);
        Seller seller = new Seller(tray);

        // Start both threads.
        baker.start();
        seller.start();

        try {
            // Main thread waits for both threads to finish.
            baker.join();
            seller.join();

        } catch (InterruptedException e) {

            System.out.println("Main thread interrupted");

            // Restore interrupted status.
            Thread.currentThread().interrupt();
        }

        System.out.println("Bakery operations completed!");
    }
}
