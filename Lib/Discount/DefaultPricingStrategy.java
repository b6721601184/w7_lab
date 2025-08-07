package Lib.Discount;
import Lib.*;
/**
 * normal pricing strategy that calculates the price of a CartItem
 * without any discounts.
 */
public class DefaultPricingStrategy implements DiscountStrategy {
    @Override
    public double calculatePrice(CartItem item) {
        return item.getProduct().getPrice() * item.getQuantity();
    }
}
