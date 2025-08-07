package Lib.Discount;
import Lib.*;

/**
 * bogo discount strategy that applies a "Buy One Get One" offer.
 * This strategy calculates the price by charging for half the quantity of items.
 */
public class BogoDiscountStrategy implements DiscountStrategy {
    @Override
    public double calculatePrice(CartItem item) {
        int quantity = item.getQuantity();
        double price = item.getProduct().getPrice();
        int quantityToPay = (quantity / 2) + (quantity % 2);
        return price * quantityToPay;
    }
}
