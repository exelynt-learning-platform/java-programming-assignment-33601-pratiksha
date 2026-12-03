
import java.io.Serializable;

// Product implements Serializable so its objects can be converted into bytes.
public class Product implements Serializable {

    // Recommended version identifier for serialization compatibility.
    private static final long serialVersionUID = 1L;

    private int productId;
    private String productName;
    private double price;

    // Constructor to initialize product details.
    public Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    // Getter methods to access private fields.
    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    // Displays product information.
    @Override
    public String toString() {
        return "Product ID: " + productId
                + ", Name: " + productName
                + ", Price: Rs. " + String.format("%.2f", price);
    }
}
