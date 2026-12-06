
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LibraryJdbcIntro {

    private static final String DRIVER_CLASS =
            "com.mysql.cj.jdbc.Driver";

    // Change these values to match your local MySQL configuration.
    private static final String URL =
            "jdbc:mysql://localhost:3306/library_db";
    private static final String USER = "root";
    private static final String PASSWORD = "your_password";

    public static void main(String[] args) {

        /*
         * JDBC stands for Java Database Connectivity.
         * It is a Java API used to connect Java applications
         * with relational databases such as MySQL.
         *
         * A JDBC driver acts as a bridge between Java and
         * the database and translates JDBC requests into
         * database-specific communication.
         */

        try {
            // Load the MySQL JDBC driver.
            Class.forName(DRIVER_CLASS);
            System.out.println("MySQL JDBC Driver loaded successfully!");

            /*
             * DriverManager manages JDBC drivers and creates
             * database connections using the database URL
             * and authentication details.
             *
             * Connection represents an active database session.
             */
            try (Connection connection =
                         DriverManager.getConnection(URL, USER, PASSWORD)) {

                System.out.println("Database connected successfully!");

                /*
                 * Statement sends SQL commands to the database.
                 * Here, executeQuery() executes a SELECT query.
                 */
                String sql = "SELECT 1 AS test_value";

                try (Statement statement = connection.createStatement();
                        /*
                         * ResultSet stores the rows returned by a SELECT query.
                         * next() moves to the next available row.
                         */
                     ResultSet resultSet = statement.executeQuery(sql)) {

                    while (resultSet.next()) {
                        int value = resultSet.getInt("test_value");
                        System.out.println("Query Result: " + value);
                    }
                }

            }

            System.out.println("JDBC Introduction Completed!");

        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found.");
            System.err.println("Check the Maven dependency.");
            e.printStackTrace();
            System.exit(1);

        } catch (SQLException e) {
            System.err.println("Database connection or SQL execution failed.");
            e.printStackTrace();
            System.exit(1);
        }
    }
}
