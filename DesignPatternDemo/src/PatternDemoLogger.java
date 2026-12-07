
interface Notification {

    // Every notification type must implement this method.
    void sendNotification(String message);
}

// Email notification implementation.
class EmailNotification implements Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("Email Notification: " + message);
    }
}

// SMS notification implementation.
class SmsNotification implements Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("SMS Notification: " + message);
    }
}

// Singleton Pattern: Only one AppLogger object can be created.
class AppLogger {

    // Private static instance shared across the application.
    private static AppLogger instance;

    // Private constructor prevents direct object creation.
    private AppLogger() {
        System.out.println("AppLogger instance created.");
    }

    // Provides a single shared instance.
    public static AppLogger getInstance() {

        if (instance == null) {
            instance = new AppLogger();
        }

        return instance;
    }

    // Logs application messages.
    public void log(String message) {
        System.out.println("Application Log: " + message);
    }
}

// Factory Pattern: Creates notification objects
// without exposing their creation logic to the caller.
class NotificationFactory {

    public static Notification createNotification(String type) {

        if (type == null) {
            throw new IllegalArgumentException(
                    "Notification type cannot be null."
            );
        }

        switch (type.toLowerCase()) {

            case "email":
                return new EmailNotification();

            case "sms":
                return new SmsNotification();

            default:
                throw new IllegalArgumentException(
                        "Unsupported notification type: " + type
                );
        }
    }
}

// Main class demonstrating Singleton and Factory patterns.
public class PatternDemoLogger {

    public static void main(String[] args) {

        System.out.println("===== SINGLETON PATTERN =====");

        // Both variables refer to the same AppLogger instance.
        AppLogger logger1 = AppLogger.getInstance();
        AppLogger logger2 = AppLogger.getInstance();

        logger1.log("Application started.");

        // Verify that both references point to the same object.
        System.out.println(
                "Are both logger instances the same? "
                        + (logger1 == logger2)
        );

        System.out.println("\n===== FACTORY PATTERN =====");

        // Factory creates an EmailNotification object.
        Notification email =
                NotificationFactory.createNotification("email");

        // Factory creates an SmsNotification object.
        Notification sms =
                NotificationFactory.createNotification("sms");

        email.sendNotification("Welcome to our application!");

        sms.sendNotification("Your verification code is 123456.");

        // Display the actual objects created by the factory.
        System.out.println(
                "Email object: " + email.getClass().getSimpleName()
        );

        System.out.println(
                "SMS object: " + sms.getClass().getSimpleName()
        );
    }
}