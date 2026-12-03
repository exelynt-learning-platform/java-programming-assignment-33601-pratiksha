                 # Library Catalogue – Java Collections and Arrays

## Project Description

The Library Catalogue is a Java application that demonstrates the use of arrays and Java Collections Framework to manage book information across multiple library branches.

It stores book prices, branch-wise book copies, book titles, unique genres, book ID mappings, and reservation requests.

The program also demonstrates different ways of traversing collections using for-each loops and Iterators.

## Concepts Used

### 1. One-Dimensional Array
- Uses `double[] bookPrices` to store book prices.
- Displays the price of each book.

### 2. Two-Dimensional Array
- Uses `int[][] branchCopies` to store the number of copies available at different branches.
- Each row represents a branch, and each column represents a book.

### 3. ArrayList
- Uses `ArrayList<String>` to store book titles.
- Allows dynamic addition of book titles.
- Uses an Iterator to display book titles.

### 4. HashSet
- Uses `HashSet<String>` to store unique book genres.
- Automatically removes duplicate values.

### 5. HashMap
- Uses `HashMap<Integer, String>` to map book IDs to book titles.
- Stores book IDs as keys and titles as values.
- Uses `Map.Entry` to iterate through key-value pairs.

### 6. Queue
- Uses `Queue<String>` with `LinkedList` implementation to store reservation requests.
- Follows FIFO (First In, First Out) order.

### 7. Iterators and For-Each Loops
- Uses Iterator to traverse book titles and reservation requests.
- Uses enhanced for-each loops to traverse genres, book prices, and HashMap entries.

### 8. Generics and Type Safety
- Uses generics such as `ArrayList<String>`, `HashSet<String>`, `HashMap<Integer, String>`, and `Queue<String>`.
- Ensures that only the specified data types can be stored.
- Reduces the need for explicit type casting.
- Helps prevent runtime type-related errors.

## Project Structure

```text
LibraryCatalogue/
│
├── LibraryCatalogue.java
└── README.md
```

## How to Compile and Run

### Step 1: Open the project directory

```bash
cd LibraryCatalogue
```

### Step 2: Compile the Java program

```bash
javac LibraryCatalogue.java
```

### Step 3: Run the program

```bash
java LibraryCatalogue
```

## Expected Output

The program displays:

- Book titles
- Unique genres
- Book ID and title mappings
- Individual book prices
- Branch-wise available copies
- Reservation requests
- Library summary

### Sample Summary Output

```text
===== LIBRARY SUMMARY =====
Total books listed: 4
Number of unique genres: 3
Total book ID records: 4
Total copies across branches: 32
Average book price: Rs. 412.50
Pending reservations: 3
```

## Learning Outcome

Through this assignment, I learned how to:

- Work with one-dimensional and two-dimensional arrays.
- Use ArrayList, HashSet, HashMap, and Queue.
- Understand FIFO operations in Queue.
- Traverse collections using Iterator and for-each loops.
- Apply generics for compile-time type safety.
- Calculate totals and averages using loops.
- Organize and display data using Java Collections Framework.

## Technologies Used

- Java
- Java Collections Framework
- Arrays
- Generics
- IntelliJ IDEA
