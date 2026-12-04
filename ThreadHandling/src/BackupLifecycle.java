
class BackupTask extends Thread {

    public BackupTask(String name) {
        super(name);
    }

    @Override
    public void run() {

        System.out.println(getName() + " started");

        try {
            // Thread enters TIMED_WAITING state while sleeping.
            Thread.sleep(3000);

        } catch (InterruptedException e) {
            System.out.println(getName() + " interrupted");
            Thread.currentThread().interrupt();
            return;
        }

        System.out.println(getName() + " completed");
    }
}

public class BackupLifecycle {

    public static void main(String[] args) {

        // Create two threads for backup operations.
        BackupTask backup1 = new BackupTask("DatabaseBackup");
        BackupTask backup2 = new BackupTask("FileBackup");

        // Set different priorities for both threads.
        // Priority is only a scheduler hint, not a guarantee.
        backup1.setPriority(Thread.MAX_PRIORITY);
        backup2.setPriority(Thread.MIN_PRIORITY);

        System.out.println("Database Backup Priority: "
                + backup1.getPriority());

        System.out.println("File Backup Priority: "
                + backup2.getPriority());

        // Before start(), the thread is in NEW state.
        System.out.println("\nBefore start:");
        System.out.println(backup1.getName() + ": "
                + backup1.getState());

        // Start both threads.
        backup1.start();
        backup2.start();

        try {
            // Wait until both threads enter sleep.
            Thread.sleep(500);

            // Sleeping threads are in TIMED_WAITING state.
            System.out.println("\nWhile threads are sleeping:");
            System.out.println(backup1.getName() + ": "
                    + backup1.getState());

            System.out.println(backup2.getName() + ": "
                    + backup2.getState());

            // join() makes the main thread wait for completion.
            backup1.join();
            backup2.join();

        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
            Thread.currentThread().interrupt();
        }

        // After join(), both threads have completed.
        // Their state becomes TERMINATED.
        System.out.println("\nAfter join:");
        System.out.println(backup1.getName() + ": "
                + backup1.getState());

        System.out.println(backup2.getName() + ": "
                + backup2.getState());

        System.out.println("\nAll backup operations completed!");
    }
}
