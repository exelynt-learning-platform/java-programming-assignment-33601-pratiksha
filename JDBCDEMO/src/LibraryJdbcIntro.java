
import java.sql.Driver;
import java.sql.DriverManager;
import java.util.Enumeration;

public class LibraryJdbcIntro {

    // Store the driver class name in one constant to avoid duplicate strings.
    private static final String DRIVER_CLASS =
            "com.mysql.cj.jdbc.Driver";

    public static void main(String[] args) {

        /*
         * What is JDBC?
         *
         * JDBC (Java Database Connectivity) is a Java API that allows
         * Java applications to communicate with relational databases.
         *
         * It helps applications connect to databases, execute SQL queries,
         * retrieve records and update database information.
         *
         * Why is a JDBC driver required?
         *
         * A JDBC driver acts as a bridge between a Java application
         * and a specific database such as MySQL or SQLite.
         * Each database provides its own JDBC driver implementation.
         */

        try {

            /*
             * Class.forName() loads the MySQL JDBC driver class.
             * Loading the driver makes it available to the JDBC application.
             *
             * The MySQL Connector/J dependency must be available
             * in the project's runtime classpath.
             */
            Class.forName(DRIVER_CLASS);

            System.out.println("MySQL JDBC Driver loaded successfully!");

            /*
             * DriverManager:
             * Manages available JDBC drivers and establishes database
             * connections using database URLs and credentials.
             */
            Enumeration<Driver> drivers = DriverManager.getDrivers();

            System.out.println("Registered JDBC Drivers:");

            while (drivers.hasMoreElements()) {
                Driver driver = drivers.nextElement();

                System.out.println(driver.getClass().getName());
            }

            /*
             * Connection:
             * Represents an active connection between a Java application
             * and a database.
             *
             * Statement:
             * Used to execute SQL statements against the database.
             *
             * ResultSet:
             * Holds the records returned by a SQL SELECT query.
             *
             * These JDBC components are used when performing actual
             * database operations.
             */

            System.out.println("JDBC driver availability confirmed.");
            System.out.println("JDBC Introduction Completed!");

        } catch (ClassNotFoundException e) {

            // Display a clear error if the MySQL driver is unavailable.
            System.err.println("ERROR: MySQL JDBC Driver not found.");
            System.err.println("Please check the Maven dependency.");

            e.printStackTrace();

            // Stop execution because driver loading was unsuccessful.
            System.exit(1);
        }
    }
}
