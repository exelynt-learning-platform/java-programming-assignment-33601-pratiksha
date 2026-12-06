
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class LoginPrepared {

    private static final String DRIVER_CLASS =
            "com.mysql.cj.jdbc.Driver";

    private static final String DB_URL =
            System.getenv("DB_URL");

    private static final String DB_USER =
            System.getenv("DB_USER");

    private static final String DB_PASSWORD =
            System.getenv("DB_PASSWORD");

    public static void main(String[] args) {

        if (DB_URL == null || DB_USER == null
                || DB_PASSWORD == null) {

            System.out.println("Database configuration is missing.");
            return;
        }

        try {
            // Load MySQL JDBC driver
            Class.forName(DRIVER_CLASS);

            // Establish database connection
            try (Connection connection =
                         DriverManager.getConnection(
                                 DB_URL, DB_USER, DB_PASSWORD);

                 Scanner scanner = new Scanner(System.in)) {

                System.out.println("Database connected successfully");

                // Get username and password from the user
                System.out.print("Enter username: ");
                String username = scanner.nextLine();

                System.out.print("Enter password: ");
                String password = scanner.nextLine();

                // Validate login using PreparedStatement
                validateLogin(connection, username, password);
            }

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
            e.printStackTrace();

        } catch (SQLException e) {
            System.out.println("Database operation failed.");
            e.printStackTrace();
        }
    }

    // Secure login validation using PreparedStatement
    private static void validateLogin(
            Connection connection,
            String username,
            String password) throws SQLException {

        String sql = "SELECT id, username FROM users "
                + "WHERE username = ? AND password = ?";

        // PreparedStatement uses placeholders to bind user input
        // as parameter values instead of SQL instructions.
        try (PreparedStatement preparedStatement =
                     connection.prepareStatement(sql)) {

            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);

            try (ResultSet resultSet =
                         preparedStatement.executeQuery()) {

                if (resultSet.next()) {
                    System.out.println("Login successful!");
                    System.out.println(
                            "Welcome, "
                                    + resultSet.getString("username")
                    );
                } else {
                    System.out.println(
                            "Invalid username or password."
                    );
                }
            }
        }
    }

    /*
     * INSECURE EXAMPLE: Statement with string concatenation
     *
     * String username = "' OR '1'='1";
     * String password = "anything";
     *
     * String sql = "SELECT * FROM users WHERE username = '"
     *         + username + "' AND password = '" + password + "'";
     *
     * This produces a condition containing:
     * username = '' OR '1'='1' AND password = 'anything'
     *
     * The injected OR condition can make the WHERE condition
     * true for unintended records, potentially bypassing login.
     *
     * Never construct SQL queries by concatenating user input.
     */

    /*
     * STATEMENT vs PREPAREDSTATEMENT
     *
     * 1. Statement example (INSECURE):
     *
     * Statement statement = connection.createStatement();
     * String sql = "SELECT * FROM users WHERE username = '"
     *         + username + "'";
     * ResultSet result = statement.executeQuery(sql);
     *
     * User input is directly combined with SQL.
     * This can allow SQL injection.
     *
     * 2. PreparedStatement example (SECURE):
     *
     * String sql = "SELECT * FROM users WHERE username = ?";
     * PreparedStatement ps = connection.prepareStatement(sql);
     * ps.setString(1, username);
     * ResultSet result = ps.executeQuery();
     *
     * User input is bound as a parameter.
     * SQL structure and user-supplied values are kept separate.
     *
     * PreparedStatement is preferred for queries containing
     * user input because it helps prevent SQL injection.
     */
}
