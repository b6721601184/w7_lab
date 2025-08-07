package Lib;

import Lib.Discount.*;
import java.util.ArrayList;

/**
 * for managing pricing strategies for products in a shopping cart.
 * This service allows adding different discount strategies for specific SKUs
 */
public class PricingService {
    private record StrategyRule(String sku, DiscountStrategy strategy) {}
    private final ArrayList<StrategyRule> strategies = new ArrayList<>();
    private final DiscountStrategy defaultStrategy = new DefaultPricingStrategy();

    /**
     * register a new pricing strategy for a specific SKU.
     * If a strategy for the SKU already exists, it will be replaced.
     * @param sku the SKU of the product to apply the strategy to
     * @param strategy strategy to apply for the product with the given SKU
     *                 If null, the strategy will be removed for the SKU.
     */
    public void addStrategy(String sku, DiscountStrategy strategy) {
        StrategyRule ruleToRemove = null;
        for (StrategyRule rule : strategies) {
            if (rule.sku().equals(sku)) {
                ruleToRemove = rule;
                break;
            }
        }
        if (ruleToRemove != null) {
            strategies.remove(ruleToRemove);
        }
        strategies.add(new StrategyRule(sku, strategy));
    }

    /**
     * calculate the price of a CartItem based on its SKU and registered strategies.
     * @param item the CartItem to calculate the price for
     * @return the calculated price based on the applicable strategy
     */
    public double calculateItemPrice(CartItem item) {
        String sku = item.getProduct().getProductId();
        for (StrategyRule rule : strategies) {
            if (rule.sku().equals(sku)) {
                return rule.strategy().calculatePrice(item);
            }
        }
        return defaultStrategy.calculatePrice(item);
    }
}