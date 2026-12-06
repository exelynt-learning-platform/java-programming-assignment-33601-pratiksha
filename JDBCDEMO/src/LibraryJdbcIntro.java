
import java.sql.Driver;
import java.sql.DriverManager;
import java.util.Enumeration;

public class LibraryJdbcIntro {

    // Store the driver class name in one constant.
    private static final String DRIVER_CLASS =
            "com.mysql.cj.jdbc.Driver";

    public static void main(String[] args) {

        /*
         * JDBC stands for Java Database Connectivity.
         *
         * JDBC is a standard Java API that allows Java applications
         * to communicate with relational databases such as MySQL,
         * Oracle and SQLite.
         *
         * A JDBC driver is required because different databases
         * use different communication protocols. The driver acts
         * as a bridge between Java and the database.
         */

        try {

            /*
             * Class.forName() loads the MySQL JDBC driver.
             * The MySQL Connector/J dependency must be available
             * in the project's classpath.
             */
            Class.forName(DRIVER_CLASS);

            System.out.println("MySQL JDBC Driver loaded successfully!");

            /*
             * DriverManager:
             * Manages registered JDBC drivers and provides database
             * connections when an application requests one.
             *
             * Connection:
             * Represents an active connection between a Java
             * application and a database. It is used to manage
             * database sessions and transactions.
             *
             * Statement:
             * Used to send SQL commands such as SELECT, INSERT,
             * UPDATE and DELETE to the database.
             *
             * ResultSet:
             * Represents the table of data returned by a SELECT
             * query. It allows Java code to read database records
             * one row at a time.
             */

            // Display all registered JDBC drivers.
            Enumeration<Driver> drivers = DriverManager.getDrivers();

            boolean driverFound = false;

            System.out.println("Registered JDBC Drivers:");

            while (drivers.hasMoreElements()) {

                Driver driver = drivers.nextElement();

                System.out.println(driver.getClass().getName());

                // Confirm that the expected MySQL driver is registered.
                if (driver.getClass().getName().equals(DRIVER_CLASS)) {
                    driverFound = true;
                }
            }

            if (driverFound) {
                System.out.println("MySQL JDBC Driver availability confirmed!");
            } else {
                System.err.println("MySQL JDBC Driver is not registered.");
                System.exit(1);
                return;
            }

            System.out.println("JDBC Introduction Completed!");

        } catch (ClassNotFoundException e) {

            // Report a clear error if the driver dependency is missing.
            System.err.println("ERROR: MySQL JDBC Driver could not be loaded.");
            System.err.println("Please check the MySQL Connector/J dependency.");

            e.printStackTrace();

            System.exit(1);
        }
    }
}
