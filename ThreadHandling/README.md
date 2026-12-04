# Order Thread Manager

## Overview

This project demonstrates Java multithreading and concurrency concepts through an order management system.

### Concepts covered

1. **Synchronized Shared Summary**
   - Multiple threads process batches of customer orders.
   - A synchronized method updates the shared order count and total amount.
   - Prevents race conditions and maintains thread safety.

2. **Producer-Consumer Problem**
   - A producer thread adds orders to a shared buffer.
   - A consumer thread retrieves and processes orders.
   - The buffer has a maximum capacity of three orders.
   - Uses `wait()` and `notifyAll()` for inter-thread communication.

3. **ExecutorService**
   - Uses a fixed thread pool with two worker threads.
   - Executes multiple invoice-generation tasks.
   - Uses `shutdown()` and `awaitTermination()` for proper resource management.

## Project Structure

```text
OrderThreadManager/
│
├── OrderThreadManager.java
└── README.md
```

## Requirements

- Java JDK 8 or above
- Command Prompt or Terminal
- Any Java IDE (IntelliJ IDEA, Eclipse or VS Code)

## How to Compile

Open the terminal in the project directory and execute:

```bash
javac OrderThreadManager.java
```

## How to Run

```bash
java OrderThreadManager
```

## Sample Output

```text
===== BATCH ORDER PROCESSING =====
Batch-Thread-1 started processing orders
Batch-Thread-2 started processing orders
Batch-Thread-1 processed order 101
Batch-Thread-2 processed order 104
Batch-Thread-1 processed order 102
Batch-Thread-2 processed order 105
Batch-Thread-1 processed order 103
Batch-Thread-2 processed order 106

===== FINAL ORDER SUMMARY =====
Total processed orders: 6
Total order amount: Rs. 13500.00

===== PRODUCER-CONSUMER PROCESSING =====
Producer added order: 1
Consumer received order: 1
Producer added order: 2
Consumer received order: 2
Producer added order: 3
Consumer received order: 3
Producer added order: 4
Consumer received order: 4
Producer added order: 5
Consumer received order: 5

===== FINAL ORDER SUMMARY =====
Total processed orders: 11
Total order amount: Rs. 21000.00

===== EXECUTOR SERVICE INVOICES =====
pool-1-thread-1 generating invoice: 1
pool-1-thread-2 generating invoice: 2
Invoice 1 generated successfully. Amount: Rs. 1000.0
Invoice 2 generated successfully. Amount: Rs. 2000.0
pool-1-thread-1 generating invoice: 3
pool-1-thread-2 generating invoice: 4
Invoice 3 generated successfully. Amount: Rs. 3000.0
Invoice 4 generated successfully. Amount: Rs. 4000.0

===== FINAL ORDER SUMMARY =====
Total processed orders: 11
Total order amount: Rs. 21000.00

All order and invoice tasks completed!
```

**Note:** The actual output order may differ because threads execute concurrently. Buffer waiting messages may also appear depending on execution timing.

## Learning Outcomes

- Understand Java multithreading.
- Implement thread-safe shared data.
- Understand producer-consumer communication.
- Use `wait()` and `notifyAll()`.
- Execute tasks using ExecutorService.
- Manage thread completion and executor shutdown.