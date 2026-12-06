
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class LibraryConnection {

    // MySQL JDBC driver class
    private static final String DRIVER_CLASS =
            "com.mysql.cj.jdbc.Driver";

    // Database configuration from environment variables
    private static final String DB_URL =
            System.getenv("DB_URL");

    private static final String DB_USER =
            System.getenv("DB_USER");

    private static final String DB_PASSWORD =
            System.getenv("DB_PASSWORD");

    public static void main(String[] args) {

        // Check database configuration
        if (DB_URL == null || DB_USER == null
                || DB_PASSWORD == null) {

            System.out.println(
                    "Database configuration is missing. "
                            + "Please set DB_URL, DB_USER and DB_PASSWORD."
            );
            return;
        }

        try {
            // Explicitly load the MySQL JDBC driver.
            // This registers the driver with DriverManager.
            Class.forName(DRIVER_CLASS);

            System.out.println("MySQL JDBC Driver loaded successfully.");

            // Establish database connection using DriverManager.
            // try-with-resources automatically closes the connection.
            try (Connection connection =
                         DriverManager.getConnection(
                                 DB_URL, DB_USER, DB_PASSWORD)) {

                System.out.println(
                        "Database connected successfully"
                );
            }

        } catch (ClassNotFoundException e) {

            System.out.println("MySQL JDBC Driver not found.");
            e.printStackTrace();

        } catch (SQLException e) {

            System.out.println("Database connection failed.");
            e.printStackTrace();
        }
    }
}
