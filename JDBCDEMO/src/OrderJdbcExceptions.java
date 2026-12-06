
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class OrderJdbcExceptions {

    private static final String URL = "jdbc:mysql://localhost:3306/jdbc_demo";
    private static final String USER = "root";
    private static final String PASSWORD = "your_password";

    public static void main(String[] args) {

        // Try-with-resources automatically closes Connection
        // and PreparedStatement after execution.
        try (Connection connection =
                     DriverManager.getConnection(URL, USER, PASSWORD);

             // Intentionally querying a missing table to trigger SQLException.
             PreparedStatement statement =
                     connection.prepareStatement(
                             "SELECT * FROM missing_orders_table")) {

            statement.executeQuery();

            System.out.println("Order records fetched successfully.");

        } catch (SQLException e) {

            // SQLState identifies the type of database error.
            System.out.println("Database operation failed.");
            System.out.println("SQL State: " + e.getSQLState());
            System.out.println("Error Code: " + e.getErrorCode());

            System.out.println(
                    "Meaningful Message: Unable to retrieve order records. "
                            + "Please check whether the orders table exists."
            );

            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
