
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Driver;
import java.util.Enumeration;

public class LibraryJdbcIntro {

    // MySQL JDBC driver class name stored in one constant.
    private static final String DRIVER_CLASS =
            "com.mysql.cj.jdbc.Driver";

    public static void main(String[] args) {

        try {
            // Load the MySQL JDBC driver.
            Class.forName(DRIVER_CLASS);

            System.out.println("MySQL JDBC Driver loaded successfully!");

            // Display registered JDBC drivers.
            Enumeration<Driver> drivers = DriverManager.getDrivers();

            while (drivers.hasMoreElements()) {
                Driver driver = drivers.nextElement();

                System.out.println("Available JDBC Driver: "
                        + driver.getClass().getName());
            }

            System.out.println("JDBC driver availability confirmed.");

        } catch (ClassNotFoundException e) {

            // Stop execution if the JDBC driver is unavailable.
            System.err.println("ERROR: MySQL JDBC Driver not found!");
            System.err.println("Check the Maven dependency in pom.xml.");
            System.exit(1);
            return;
        }

        // JDBC concepts:
        // DriverManager: Manages JDBC drivers and database connections.
        // Connection: Represents a connection to the database.
        // Statement: Executes SQL queries against the database.
        // ResultSet: Stores the results returned by SELECT queries.

        System.out.println("JDBC Introduction Completed!");
    }
}
