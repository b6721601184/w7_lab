package Lib.Discount;
import Lib.*;

/**
 * strategy for applying bulk discounts to CartItems.
 * This strategy applies a discount if the quantity of the item meets or exceeds a specified minimum.
 */
public class BulkDiscountStrategy implements DiscountStrategy {
    private final int minimumQuantity;
    private final double discountPercentage;

    public BulkDiscountStrategy(int minimumQuantity, double discountPercentage) {
        this.minimumQuantity = minimumQuantity;
        this.discountPercentage = discountPercentage;
    }

    @Override
    public double calculatePrice(CartItem item) {
        double originalPrice = item.getProduct().getPrice() * item.getQuantity();
        if (item.getQuantity() >= minimumQuantity) {
            return originalPrice * (1.0 - discountPercentage);
        }
        return originalPrice;
    }
}
