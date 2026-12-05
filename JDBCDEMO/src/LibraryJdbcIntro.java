
import java.sql.Driver;
import java.sql.DriverManager;
import java.util.Enumeration;

public class LibraryJdbcIntro {

    public static void main(String[] args) {

        // JDBC (Java Database Connectivity) is an API
        // used to connect Java applications with databases.

        // DriverManager manages JDBC drivers and establishes
        // database connections.

        // Connection represents an active database connection.

        // Statement executes SQL queries such as SELECT,
        // INSERT, UPDATE and DELETE.

        // ResultSet stores records returned by SELECT queries.

        try {

            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            System.out.println("MySQL JDBC Driver loaded successfully!");

            // Display available JDBC drivers
            Enumeration<Driver> drivers = DriverManager.getDrivers();

            System.out.println("\nAvailable JDBC Drivers:");

            while (drivers.hasMoreElements()) {
                Driver driver = drivers.nextElement();
                System.out.println(driver.getClass().getName());
            }

            System.out.println("\nJDBC Introduction Completed!");

        } catch (ClassNotFoundException e) {

            System.out.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
        }
    }
}
