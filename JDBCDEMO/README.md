
# JDBC Introduction

## Overview
This project demonstrates the basics of Java Database Connectivity (JDBC).

## Concepts Covered
- JDBC architecture
- DriverManager
- Connection
- Statement
- ResultSet
- MySQL JDBC driver loading and registration

## Dependency
MySQL Connector/J is managed through Maven in pom.xml.

## How to Run

Compile the project:

```bash
mvn clean compile
```

Run the program:

```bash
mvn exec:java -Dexec.mainClass=LibraryJdbcIntro
```

## Expected Output

MySQL JDBC Driver loaded successfully.
Available JDBC Driver: com.mysql.cj.jdbc.Driver
JDBC driver is available and registered successfully.
