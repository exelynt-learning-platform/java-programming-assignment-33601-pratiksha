## Discount Calculator – JUnit 5 Testing

### Overview

Created `DiscountCalculator.java` to calculate discounts using three different methods:

- Percentage discount
- Flat discount
- No discount

Created `DiscountCalculatorTest.java` using JUnit 5 to verify the calculation results and exception handling.

### Test Cases

| Test Case | Expected Result |
|---|---|
| Percentage discount (10% of 1000) | 900 |
| Flat discount (200 from 1000) | 800 |
| No discount | 1000 |
| Negative price | IllegalArgumentException |

### JUnit 5 Features Used

- `@Test` – Marks methods as test cases.
- `assertEquals()` – Checks whether actual and expected results match.
- `assertThrows()` – Checks whether the expected exception is thrown.

### Test Execution

Command:

```bash
mvn test
```

### Sample Test Run Summary

```text
Tests run: 4, Failures: 0,
Errors: 0, Skipped: 0

BUILD SUCCESS
```

### Conclusion

All four test methods passed successfully. The discount calculator correctly handles percentage discounts, flat discounts, no-discount cases and negative price validation.
