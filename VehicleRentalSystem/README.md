# Vehicle Rental System

## Overview

This project is a simple Vehicle Rental System developed using Java.

It demonstrates important Object-Oriented Programming (OOP) concepts:

- Encapsulation
- Abstraction
- Inheritance
- Polymorphism
- Method Overriding
- Interfaces
- Exception Handling
- ArrayList Collections

## Project Structure

```text
VehicleRentalSystem/
├── src/
│   └── rental/
│       ├── Vehicle.java
│       ├── Rentable.java
│       ├── Car.java
│       ├── Bike.java
│       ├── RentalSystem.java
│       └── Main.java
├── README.md
└── out/
```

## Features

- Abstract Vehicle parent class.
- Car and Bike child classes.
- Rentable interface for rental operations.
- Private fields with getters and setters.
- Runtime polymorphism using Vehicle references.
- ArrayList to store and display vehicles.
- Rent calculation based on the number of days.
- Exception handling for already-rented vehicles and negative rental days.

## How to Compile and Run

### Prerequisites

- Java JDK 25 or another compatible Java version.
- Command Prompt or PowerShell.

### Step 1: Navigate to the project directory

```bash
cd VehicleRentalSystem
```

### Step 2: Compile Java files

```bash
javac -d out src/rental/*.java
```

### Step 3: Run the program

```bash
java -cp out rental.Main
```

## Sample Program Run

```text
--- Available Vehicles ---
Vehicle ID: 101
Daily Rate: 2000.0
Rent for 3 days: 6000.0
------------------
Vehicle ID: 102
Daily Rate: 800.0
Rent for 3 days: 2400.0
------------------

--- Rental Operations ---
Car rented successfully.
Error: Car is already rented.
Car rent for 5 days: 10000.0
Error: Days cannot be negative.
Car returned successfully.
```

## OOP Concepts Demonstrated

| Concept | Implementation |
|---|---|
| Encapsulation | Private fields and getters/setters |
| Abstraction | Abstract Vehicle class and Rentable interface |
| Inheritance | Car and Bike extend Vehicle |
| Polymorphism | Vehicle references hold child objects |
| Exception Handling | try-catch and throw |
| Collections | ArrayList |

## Author

Java Programming Assignment - Vehicle Rental System