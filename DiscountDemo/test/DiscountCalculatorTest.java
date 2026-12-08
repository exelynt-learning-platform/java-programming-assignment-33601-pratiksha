
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DiscountCalculatorTest {

    DiscountCalculator calculator = new DiscountCalculator();

    // Test percentage discount calculation.
    @Test
    public void testPercentageDiscount() {

        double result =
                calculator.calculatePercentageDiscount(1000, 10);

        assertEquals(900.0, result, 0.001);
    }

    // Test flat discount calculation.
    @Test
    public void testFlatDiscount() {

        double result =
                calculator.calculateFlatDiscount(1000, 200);

        assertEquals(800.0, result, 0.001);
    }

    // Test price when no discount is applied.
    @Test
    public void testNoDiscount() {

        double result = calculator.calculateNoDiscount(1000);

        assertEquals(1000.0, result, 0.001);
    }

    // Test that negative prices throw IllegalArgumentException.
    @Test
    public void testNegativePrice() {

        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculatePercentageDiscount(-100, 10));

        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateFlatDiscount(-100, 20));

        assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateNoDiscount(-100));
    }
}
