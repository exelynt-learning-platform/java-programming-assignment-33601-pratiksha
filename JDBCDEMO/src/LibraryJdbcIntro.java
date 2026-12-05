
import java.sql.Driver;
import java.sql.DriverManager;
import java.util.Enumeration;

public class LibraryJdbcIntro {

    public static void main(String[] args) {

        // JDBC (Java Database Connectivity) is an API
        // used to connect Java applications to databases.

        // DriverManager manages JDBC drivers and creates
        // database connections.

        // Connection represents an active database connection.

        // Statement executes SQL queries.

        // ResultSet stores the records returned by SELECT queries.

        try {

            // Load the MySQL JDBC driver.
            Class.forName("com.mysql.cj.jdbc.Driver");

            System.out.println("MySQL JDBC Driver loaded successfully!");

            // Confirm that the driver is registered.
            Enumeration<Driver> drivers = DriverManager.getDrivers();

            boolean driverFound = false;

            while (drivers.hasMoreElements()) {

                Driver driver = drivers.nextElement();

                if (driver.getClass().getName()
                        .equals("com.mysql.cj.jdbc.Driver")) {

                    driverFound = true;

                    System.out.println(
                            "Confirmed Driver: " +
                                    driver.getClass().getName()
                    );
                }
            }

            if (driverFound) {
                System.out.println("MySQL JDBC Driver is available!");
            } else {
                System.out.println("MySQL JDBC Driver is not registered!");
            }

            System.out.println("JDBC Introduction Completed!");

        } catch (ClassNotFoundException e) {

            System.out.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
        }
    }
}
