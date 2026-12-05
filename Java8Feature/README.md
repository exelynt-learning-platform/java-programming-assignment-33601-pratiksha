
# Product Sales Processor

## Overview

ProductSalesProcessor is a Java application that demonstrates Java 8 features using product sales data.

The program maintains product details such as ID, name, price, category, and launch date.

### Features

1. Product class with encapsulation.
2. Lambda expressions and Stream API.
3. Filter products based on category.
4. Increase product prices by 10% using map().
5. Calculate total and average prices using reduce().
6. Collect updated products into a new List.
7. Use Optional to handle missing products.
8. Use method references to simplify code.
9. Calculate product age using LocalDate and Period.

## Technologies Used

- Java 25 (LTS)
- Java 8 Stream API
- Optional
- Lambda Expressions
- Method References
- Java Date and Time API
- IntelliJ IDEA

## Project Structure

```text
ProductSalesProcessor/
│
├── ProductSalesProcessor.java
└── README.md
```

## How to Compile

Open the terminal in the project directory.

Run:

```bash
javac ProductSalesProcessor.java
```

## How to Run

```bash
java ProductSalesProcessor
```

## Sample Program Output

```text
===== Products After 10% Price Increase =====

Laptop - Rs. 55000
Mobile - Rs. 22000
Headphones - Rs. 3300
Monitor - Rs. 13200

Total Updated Price: Rs. 93500
Average Updated Price: Rs. 23375

===== Find Product =====

Found Product: Laptop
Search Result for ID 999: Product not found

===== Product Age =====

Laptop - 2 years, 10 months, 20 days old
Mobile - 1 years, 8 months, 25 days old
Headphones - 3 years, 6 months, 4 days old
Monitor - 2 years, 0 months, 15 days old
```

Note: Product ages depend on the current system date.
Floating-point values may have minor decimal precision differences.

## Java 8 Concepts Demonstrated

| Concept | Usage |
|---|---|
| Lambda | Filtering and mapping products |
| Stream API | Processing product collections |
| filter() | Filtering by category |
| map() | Increasing product prices |
| collect() | Collecting updated products |
| reduce() | Calculating total price |
| Optional | Handling missing products |
| Method Reference | Printing product details |
| LocalDate | Storing launch dates |
| Period | Calculating product age |

## Author

Java Programming Assignment
