
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Enumeration;

public class LibraryJdbcIntro {

    public static void main(String[] args) {

        // JDBC (Java Database Connectivity) is an API
        // used to connect Java applications with databases
        // like MySQL, Oracle and SQLite.

        // DriverManager:
        // Manages database drivers and establishes connections
        // between Java applications and databases.

        // Connection:
        // Represents an active connection between Java
        // application and database.

        // Statement:
        // Used to execute SQL queries such as SELECT,
        // INSERT, UPDATE and DELETE.

        // ResultSet:
        // Stores the data returned by a SELECT query
        // and allows us to retrieve records row by row.

        try {

            // Load the MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            System.out.println("MySQL JDBC Driver loaded successfully!");

            // Check registered JDBC drivers
            Enumeration<Driver> drivers =
                    DriverManager.getDrivers();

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
