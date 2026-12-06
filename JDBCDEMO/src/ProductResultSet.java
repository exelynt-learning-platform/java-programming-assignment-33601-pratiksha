
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;

public class ProductResultSet {

    private static final String DRIVER_CLASS =
            "com.mysql.cj.jdbc.Driver";

    // Read database configuration from environment variables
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

            System.out.println("Database configuration is missing.");
            return;
        }

        try {
            // Load MySQL JDBC driver
            Class.forName(DRIVER_CLASS);

            // Establish database connection
            try (Connection connection =
                         DriverManager.getConnection(
                                 DB_URL, DB_USER, DB_PASSWORD)) {

                System.out.println("Database connected successfully");

                // SQL query to fetch all product records
                String sql = "SELECT * FROM products";

                try (PreparedStatement statement =
                             connection.prepareStatement(sql);

                     // Execute query and store returned records
                     ResultSet resultSet = statement.executeQuery()) {

                    // Get metadata about the ResultSet columns
                    ResultSetMetaData metaData =
                            resultSet.getMetaData();

                    int columnCount = metaData.getColumnCount();

                    // Display column names and data types
                    System.out.println("\nProduct Column Information:");

                    for (int i = 1; i <= columnCount; i++) {

                        System.out.println(
                                "Column Name: "
                                        + metaData.getColumnName(i)
                                        + ", Data Type: "
                                        + metaData.getColumnTypeName(i)
                        );
                    }

                    // Display all product records
                    System.out.println("\nProduct Records:");

                    // next() moves the cursor to the next row.
                    // It returns false when no more rows are available.
                    while (resultSet.next()) {

                        for (int i = 1; i <= columnCount; i++) {

                            System.out.print(
                                    metaData.getColumnName(i)
                                            + ": "
                                            + resultSet.getObject(i)
                                            + " | "
                            );
                        }

                        System.out.println();
                    }
                }
            }

        } catch (ClassNotFoundException e) {

            System.out.println("MySQL JDBC Driver not found.");
            e.printStackTrace();

        } catch (SQLException e) {

            System.out.println("Database operation failed.");
            e.printStackTrace();
        }
    }
}
