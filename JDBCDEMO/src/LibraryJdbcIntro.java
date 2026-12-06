
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Enumeration;

public class LibraryJdbcIntro {

    // MySQL JDBC driver class name
    private static final String DRIVER_CLASS =
            "com.mysql.cj.jdbc.Driver";

    public static void main(String[] args) {

        try {
            // Class.forName() loads the MySQL JDBC driver.
            // The driver registers itself with DriverManager.
            Class.forName(DRIVER_CLASS);

            System.out.println("MySQL JDBC Driver loaded successfully.");

            // DriverManager manages JDBC drivers and helps
            // applications establish database connections.

            // Connection represents an active connection
            // between a Java application and a database.

            // Statement is used to execute SQL queries
            // against the connected database.

            // ResultSet stores the data returned by a SELECT query
            // and allows us to retrieve records row by row.

            // Display all registered JDBC drivers.
            Enumeration<Driver> drivers =
                    DriverManager.getDrivers();

            boolean driverAvailable = false;

            while (drivers.hasMoreElements()) {
                Driver driver = drivers.nextElement();

                System.out.println(
                        "Available JDBC Driver: "
                                + driver.getClass().getName()
                );

                if (driver.getClass().getName()
                        .equals(DRIVER_CLASS)) {
                    driverAvailable = true;
                }
            }

            if (driverAvailable) {
                System.out.println(
                        "JDBC driver is available and registered successfully."
                );
            } else {
                System.out.println(
                        "JDBC driver registration failed."
                );
            }

        } catch (ClassNotFoundException e) {
            System.out.println(
                    "MySQL JDBC Driver not found. Check Maven dependencies."
            );
            e.printStackTrace();
        }
    }
}
