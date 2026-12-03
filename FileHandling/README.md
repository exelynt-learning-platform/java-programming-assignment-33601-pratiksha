# Product Serialization and Deserialization

## Project Description

This Java project demonstrates object serialization and deserialization using Java I/O streams.

It creates Product objects, writes them into a binary file named `products.dat` using `ObjectOutputStream`, and reads them back using `ObjectInputStream`.

## Classes Used

### 1. Product.java
- Implements the `Serializable` interface.
- Contains product ID, product name and price.
- Uses private fields and a constructor.
- Includes getter methods and `toString()`.

### 2. ProductSerialization.java
- Creates an ArrayList of Product objects.
- Uses `FileOutputStream` and `ObjectOutputStream` to serialize objects.
- Uses `FileInputStream` and `ObjectInputStream` to deserialize objects.
- Displays the retrieved product details.

## Java Concepts Used

- Serialization
- Deserialization
- Serializable interface
- ObjectOutputStream
- ObjectInputStream
- FileOutputStream
- FileInputStream
- ArrayList
- Exception handling
- Try-with-resources
- Encapsulation

## Project Structure

```text
ProductSerialization/
│
├── Product.java
├── ProductSerialization.java
├── README.md
└── .gitignore
```

Note: `products.dat` is generated automatically when the program runs and is not included in Git submission.

## How to Compile and Run

Compile:

```bash
javac Product.java ProductSerialization.java
```

Run:

```bash
java ProductSerialization
```

## Console Output

```text
Products serialized successfully.

===== DESERIALIZED PRODUCTS =====
Product ID: 101, Name: Laptop, Price: Rs. 55000.00
Product ID: 102, Name: Mobile, Price: Rs. 25000.00
Product ID: 103, Name: Headphones, Price: Rs. 2500.00

Total products retrieved: 3
```

## Learning Outcome

Through this assignment, I learned:

1. How to implement the Serializable interface.
2. How to serialize Java objects using ObjectOutputStream.
3. How to deserialize objects using ObjectInputStream.
4. How to write and read objects using file streams.
5. How to handle IOException and ClassNotFoundException.
6. How to use try-with-resources for automatic resource management.

## Important Note

The `products.dat` file is generated during program execution. It should not be committed to the Git repository.
