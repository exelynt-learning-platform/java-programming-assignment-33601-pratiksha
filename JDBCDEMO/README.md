
# Library Management System - JDBC

## Overview

Library Management System is a menu-driven Java console application
developed using JDBC and MySQL.

It allows users to manage library books through basic CRUD operations.

### Features

1. Add a new book.
2. View all available books.
3. Update existing book details.
4. Delete a book using its ID.
5. Exit the application.

### Technologies Used

- Java
- JDBC
- MySQL
- MySQL Connector/J
- IntelliJ IDEA

## Database Setup

1. Start your MySQL server.
2. Create the database:

   ```sql
   CREATE DATABASE jdbc_demo;
   ```

3. Select the database:

   ```sql
   USE jdbc_demo;
   ```

4. Execute the SQL statements in `schema.sql`.
5. The books table will be created with the following columns:

   - id (INT, Primary Key, Auto Increment)
   - title (VARCHAR)
   - author (VARCHAR)
   - price (DECIMAL)

## Environment Configuration

Configure the following environment variables before running:

- DB_URL: jdbc:mysql://localhost:3306/jdbc_demo
- DB_USER: Your MySQL username
- DB_PASSWORD: Your MySQL password

Never commit database passwords or credentials to GitHub.

## Compile and Run

Make sure MySQL Connector/J is available in the project classpath.

### Windows Command Prompt

Set environment variables:

```cmd
set DB_URL=jdbc:mysql://localhost:3306/jdbc_demo
set DB_USER=root
set DB_PASSWORD=your_actual_password
```

Compile:

```cmd
javac -cp ".;mysql-connector-j-9.5.0.jar" src/LibraryManagementApp.java
```

Run:

```cmd
java -cp "src;mysql-connector-j-9.5.0.jar" LibraryManagementApp
```

Replace the JAR filename with your actual Connector/J filename if different.

## Sample Program Run

```text
Connected to Library Database!

=================================
     LIBRARY MANAGEMENT SYSTEM
=================================
1. Add Book
2. View All Books
3. Update Book
4. Delete Book
5. Exit
=================================
Enter your choice: 1

--- Add New Book ---
Enter book title: Java Programming
Enter author name: James Gosling
Enter book price: 650
Book added successfully!

=================================
     LIBRARY MANAGEMENT SYSTEM
=================================
1. Add Book
2. View All Books
3. Update Book
4. Delete Book
5. Exit
=================================
Enter your choice: 2

--- All Books ---
ID    | Title                     | Author               | Price
-----------------------------------------------------------------------
1     | Java Programming          | James Gosling        | 650.00

=================================
     LIBRARY MANAGEMENT SYSTEM
=================================
1. Add Book
2. View All Books
3. Update Book
4. Delete Book
5. Exit
=================================
Enter your choice: 3

--- Update Book ---
Enter book ID to update: 1
Enter new title: Advanced Java
Enter new author: James Gosling
Enter new price: 750
Book updated successfully!

=================================
     LIBRARY MANAGEMENT SYSTEM
=================================
1. Add Book
2. View All Books
3. Update Book
4. Delete Book
5. Exit
=================================
Enter your choice: 4

--- Delete Book ---
Enter book ID to delete: 1
Book deleted successfully!

=================================
     LIBRARY MANAGEMENT SYSTEM
=================================
1. Add Book
2. View All Books
3. Update Book
4. Delete Book
5. Exit
=================================
Enter your choice: 5

Thank you for using Library Management System!
```

## Exception Handling

- SQLException: Handles database connection and query errors.
- NumberFormatException: Handles invalid numeric input.
- IllegalArgumentException: Handles invalid book details.
- Try-with-resources: Automatically closes database resources.

## Project Structure

```text
JDBCDEMO/
├── src/
│   └── LibraryManagementApp.java
├── schema.sql
├── README.md
└── .gitignore
```

## GitHub Submission

1. Commit the Java source file.
2. Commit schema.sql.
3. Commit README.md.
4. Push the changes to a feature branch.
5. Open a Pull Request against the parent branch.
