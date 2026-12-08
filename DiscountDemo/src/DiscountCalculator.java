
public class DiscountCalculator {

    // Calculate discount based on percentage.
    public double calculatePercentageDiscount(
            double price, double percentage) {

        validatePrice(price);

        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException(
                    "Percentage must be between 0 and 100");
        }

        return price - (price * percentage / 100);
    }

    // Calculate discount based on a fixed amount.
    public double calculateFlatDiscount(
            double price, double discount) {

        validatePrice(price);

        if (discount < 0) {
            throw new IllegalArgumentException(
                    "Discount cannot be negative");
        }

        return Math.max(0, price - discount);
    }

    // Return original price when no discount is applied.
    public double calculateNoDiscount(double price) {

        validatePrice(price);

        return price;
    }

    // Validate price before performing calculations.
    private void validatePrice(double price) {

        if (price < 0) {
            throw new IllegalArgumentException(
                    "Price cannot be negative");
        }
    }
}
