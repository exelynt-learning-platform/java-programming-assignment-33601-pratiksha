
class SeatBooking {

    // Shared seat counter accessed by multiple threads.
    private int availableSeats = 5;

    // Method without synchronization.
    // Multiple threads can access this method simultaneously,
    // which may cause a race condition.
    public void bookSeatWithoutSync(String userName) {

        if (availableSeats > 0) {

            System.out.println(userName + " is trying to book a seat");

            try {
                // Simulate delay to make race conditions easier to observe.
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            availableSeats--;

            System.out.println(userName
                    + " booked a seat. Remaining: " + availableSeats);
        } else {
            System.out.println(userName + ": No seats available");
        }
    }

    // Synchronized method allows only one thread at a time
    // to access this method on the same SeatBooking object.
    public synchronized void bookSeatWithSync(String userName) {

        if (availableSeats > 0) {

            System.out.println(userName + " is trying to book a seat");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            availableSeats--;

            System.out.println(userName
                    + " booked a seat. Remaining: " + availableSeats);
        } else {
            System.out.println(userName + ": No seats available");
        }
    }

    // Returns the current available seat count.
    public int getAvailableSeats() {
        return availableSeats;
    }

    // Reset seat count for the next demonstration.
    public void resetSeats() {
        availableSeats = 5;
    }
}

// Thread class for booking seats.
class BookingThread extends Thread {

    private SeatBooking booking;
    private boolean useSynchronization;

    public BookingThread(String name, SeatBooking booking,
                         boolean useSynchronization) {
        super(name);
        this.booking = booking;
        this.useSynchronization = useSynchronization;
    }

    @Override
    public void run() {

        if (useSynchronization) {
            booking.bookSeatWithSync(getName());
        } else {
            booking.bookSeatWithoutSync(getName());
        }
    }
}

public class SeatBookingSync {

    public static void main(String[] args)
            throws InterruptedException {

        SeatBooking booking = new SeatBooking();

        System.out.println("===== WITHOUT SYNCHRONIZATION =====");

        // Create multiple threads sharing the same booking object.
        BookingThread user1 =
                new BookingThread("User-1", booking, false);

        BookingThread user2 =
                new BookingThread("User-2", booking, false);

        BookingThread user3 =
                new BookingThread("User-3", booking, false);

        BookingThread user4 =
                new BookingThread("User-4", booking, false);

        BookingThread user5 =
                new BookingThread("User-5", booking, false);

        BookingThread user6 =
                new BookingThread("User-6", booking, false);

        // Start all booking threads simultaneously.
        user1.start();
        user2.start();
        user3.start();
        user4.start();
        user5.start();
        user6.start();

        // Wait for all threads to complete.
        user1.join();
        user2.join();
        user3.join();
        user4.join();
        user5.join();
        user6.join();

        System.out.println("Final available seats without sync: "
                + booking.getAvailableSeats());

        System.out.println("\n===== WITH SYNCHRONIZATION =====");

        // Reset the seat counter before the second demonstration.
        booking.resetSeats();

        // Create six threads sharing the same booking object.
        BookingThread syncUser1 =
                new BookingThread("User-1", booking, true);

        BookingThread syncUser2 =
                new BookingThread("User-2", booking, true);

        BookingThread syncUser3 =
                new BookingThread("User-3", booking, true);

        BookingThread syncUser4 =
                new BookingThread("User-4", booking, true);

        BookingThread syncUser5 =
                new BookingThread("User-5", booking, true);

        BookingThread syncUser6 =
                new BookingThread("User-6", booking, true);

        // Start all synchronized booking threads.
        syncUser1.start();
        syncUser2.start();
        syncUser3.start();
        syncUser4.start();
        syncUser5.start();
        syncUser6.start();

        // Wait until all booking threads finish.
        syncUser1.join();
        syncUser2.join();
        syncUser3.join();
        syncUser4.join();
        syncUser5.join();
        syncUser6.join();

        System.out.println("Final available seats with sync: "
                + booking.getAvailableSeats());
    }
}
