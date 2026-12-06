
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class LibraryConnection {

    // Read database configuration from environment variables.
    // Never hardcode database passwords in source code.

    private static final String DB_URL =
            System.getenv("DB_URL");

    private static final String DB_USER =
            System.getenv("DB_USER");

    private static final String DB_PASSWORD =
            System.getenv("DB_PASSWORD");

    public static void main(String[] args) {

        // Check whether database configuration is available.
        if (DB_URL == null || DB_USER == null
                || DB_PASSWORD == null) {

            System.out.println(
                    "Database configuration is missing. "
                            + "Please set DB_URL, DB_USER and DB_PASSWORD."
            );
            return;
        }

        // try-with-resources automatically closes the connection
        // when the try block finishes, even if an exception occurs.
        try (Connection connection =
                     DriverManager.getConnection(
                             DB_URL, DB_USER, DB_PASSWORD)) {

            if (connection.isValid(5)) {
                System.out.println(
                        "Database connected successfully"
                );
            }

        } catch (SQLException e) {
            System.out.println("Database connection failed.");
            System.out.println("Error: " + e.getMessage());
        }
    }
}
