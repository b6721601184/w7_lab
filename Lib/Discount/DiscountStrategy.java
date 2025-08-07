package Lib.Discount;
import Lib.*;

/**
 * Interface  for defining discount strategies.
 */
public interface DiscountStrategy {
    /**
     * Calculate the price of a CartItem based on the discount strategy.
     * @param item the CartItem to calculate the price for
     * @return the calculated price after applying the discount
     *         (must be non-negative)
     */
    double calculatePrice(CartItem item);
}