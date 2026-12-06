
## Book CRUD Application

### Overview
A Java JDBC application demonstrating CRUD operations
using a MySQL database.

### Features
- Create and insert book records.
- Retrieve and display all books.
- Update the price of an existing book.
- Delete a book using its ID.

### Database
Database: library_db
Table: books

Run schema.sql in MySQL Workbench before executing
the Java application.

### JDBC Concepts
- DriverManager: Establishes database connections.
- Connection: Represents the database connection.
- PreparedStatement: Executes parameterized SQL queries.
- ResultSet: Retrieves records from SELECT queries.
- try-with-resources: Automatically closes JDBC resources.

### Run
Execute BookCrud.java from IntelliJ IDEA.

Configure DB_URL, DB_USER and DB_PASSWORD
as environment variables before running.
