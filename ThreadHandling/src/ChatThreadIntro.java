
public class ChatThreadIntro {

    public static void main(String[] args) {

        // Main thread: Every Java program starts execution from the main thread.
        System.out.println("Main thread started");
        System.out.println("Thread name: " +
                Thread.currentThread().getName());

        // Creating a child thread to send new message notifications.
        Thread childThread = new Thread(() -> {

            // Child thread executes independently of the main thread.
            for (int i = 1; i <= 3; i++) {
                System.out.println("New message notification " + i);

                // Display the current child thread name.
                System.out.println("Thread name: " +
                        Thread.currentThread().getName());
            }

        }, "ChatNotificationThread");

        // Starting the child thread.
        childThread.start();

        // Main thread continues executing.
        for (int i = 1; i <= 3; i++) {
            System.out.println("Main thread: Checking chat messages " + i);
        }

        System.out.println("Main thread completed");
    }
}
