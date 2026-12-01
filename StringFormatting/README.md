# Employee Salaries Management System

## Description
A Java program that reads employee names and salaries, validates salary values, calculates bonuses, and displays salary details. It demonstrates exception handling, String methods, type conversion, autoboxing, unboxing, Math, and Random classes.

## Features
- Read employee names and salaries using Scanner.
- Format employee names using String methods.
- Convert String input using `Integer.parseInt()` and `Double.parseDouble()`.
- Demonstrate autoboxing and unboxing.
- Create a custom `InvalidSalaryException` for negative or unrealistic salaries.
- Handle exceptions using try-catch-finally.
- Handle `InputMismatchException` and `NumberFormatException` separately.
- Generate random employee bonuses using the Random class.
- Calculate total and average salaries using Math operations.

## Java Concepts Used
1. **Scanner:** Reads employee information from the keyboard.
2. **String Methods:** Uses `trim()`, `substring()`, `toUpperCase()`, and `toLowerCase()`.
3. **Type Conversion:** Uses `Integer.parseInt()` and `Double.parseDouble()`.
4. **Autoboxing:** Converts primitive double into Double.
5. **Unboxing:** Converts Double into primitive double.
6. **Custom Exception:** Implements `InvalidSalaryException`.
7. **Exception Handling:** Uses try, catch, and finally.
8. **Math Class:** Uses `Math.round()` for average salary calculation.
9. **Random Class:** Generates a random bonus between 1000 and 5000.

## Salary Validation
- Salary must not be negative.
- Salary must not exceed 10,000,000.
- Invalid salary values trigger `InvalidSalaryException`.

## How to Compile and Run

Compile the program:

```bash
javac EmployeeSalaries.java
```

Run the program:

```bash
java EmployeeSalaries
```

## Sample Output

```text
Enter number of employees: 2

Employee 1
Enter employee name: pratiksha
Enter employee salary: 50000

Employee Details:
Name: Pratiksha
Original Salary: 50000.0
Bonus: 2500
Final Salary: 52500.0

Employee 2
Enter employee name: rahul
Enter employee salary: 60000

Employee Details:
Name: Rahul
Original Salary: 60000.0
Bonus: 3000
Final Salary: 63000.0

Total Salary: 110000.0
Average Salary: 55000

Employee salary processing completed.
```

*Note: Bonus values are randomly generated, so actual output may vary.*

## Files
- `EmployeeSalaries.java` – Main program containing employee salary processing and exception handling.
- `README.md` – Project description, Java concepts, and execution instructions.

## Author
Java Programming Assignment