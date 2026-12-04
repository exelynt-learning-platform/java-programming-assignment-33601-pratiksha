
// Runnable interface defines the upload task.
class UploadTask implements Runnable {

    private String imageName;

    // Constructor to initialize the image name.
    public UploadTask(String imageName) {
        this.imageName = imageName;
    }

    // run() contains the image upload logic.
    @Override
    public void run() {

        // Display upload start message.
        System.out.println(imageName + " upload started");

        try {
            // Simulate upload time of 2 seconds.
            Thread.sleep(2000);

        } catch (InterruptedException e) {

            System.out.println(imageName + " upload interrupted");

            // Restore interrupted status.
            Thread.currentThread().interrupt();
            return;
        }

        // Display upload completion message.
        System.out.println(imageName + " upload completed");

        // Display the thread handling the upload.
        System.out.println("Uploaded by: "
                + Thread.currentThread().getName());
    }
}

public class UploadSimulator {

    public static void main(String[] args) {

        System.out.println("Image upload process started!");

        // Create three independent upload tasks.
        UploadTask task1 = new UploadTask("Photo1.jpg");
        UploadTask task2 = new UploadTask("Photo2.png");
        UploadTask task3 = new UploadTask("Photo3.jpeg");

        // Pass Runnable tasks to Thread objects.
        Thread thread1 = new Thread(task1, "Upload-Thread-1");
        Thread thread2 = new Thread(task2, "Upload-Thread-2");
        Thread thread3 = new Thread(task3, "Upload-Thread-3");

        // Start all three uploads concurrently.
        thread1.start();
        thread2.start();
        thread3.start();

        try {
            // Main thread waits until all uploads finish.
            thread1.join();
            thread2.join();
            thread3.join();

        } catch (InterruptedException e) {

            System.out.println("Main thread interrupted");

            // Restore interrupted status.
            Thread.currentThread().interrupt();
            return;
        }

        // This message prints only after all uploads complete.
        System.out.println("All image uploads completed!");
    }
}
