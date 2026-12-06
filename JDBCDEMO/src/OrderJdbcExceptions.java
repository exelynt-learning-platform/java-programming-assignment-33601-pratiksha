
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class OrderJdbcExceptions {

    private static final String URL =
            System.getenv("DB_URL") != null
                    ? System.getenv("DB_URL")
                    : "jdbc:mysql://localhost:3306/jdbc_demo";

    private static final String USER = System.getenv("DB_USER");
    private static final String PASSWORD = System.getenv("DB_PASSWORD");

    public static void main(String[] args) {

        if (USER == null || PASSWORD == null) {
            System.out.println(
                    "Database credentials are missing. "
                            + "Please configure DB_USER and DB_PASSWORD."
            );
            return;
        }

        try (Connection connection =
                     DriverManager.getConnection(URL, USER, PASSWORD);

             // Intentionally querying a missing table to trigger SQLException.
             PreparedStatement statement =
                     connection.prepareStatement(
                             "SELECT * FROM missing_orders_table")) {

            statement.executeQuery();

            System.out.println("Order records fetched successfully.");

        } catch (SQLException e) {

            System.out.println("Database operation failed.");
            System.out.println("SQL State: " + e.getSQLState());
            System.out.println("Error Code: " + e.getErrorCode());

            System.out.println(
                    "Unable to retrieve order records. "
                            + "Please check the database table and connection."
            );

            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
