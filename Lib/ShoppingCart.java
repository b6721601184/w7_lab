package Lib;
import java.util.ArrayList ;

/**
 * ADT for a shopping cart.
 */
public class ShoppingCart {
    private ArrayList<CartItem> items;
    private PricingService pricingService;
    private ProductCatalog productCatalog;

    // Rep Invariant (RI):
    //  - items, pricingService, productCatalog are not null.
    //  - no element in items is null.
    //  - no two CartItems in items have the same Product.
    //
    // Abstraction Function (AF):
    //  - AF(items, ...) = A shopping cart containing the specified items.

    private void checkRep() {
        if (items == null || pricingService == null || productCatalog == null) {
            throw new RuntimeException("RI violated: core components cannot be null.");
        }
        ArrayList<Product> seenProducts = new ArrayList<>();
        for (CartItem item : items) {
            if (item == null) {
                throw new RuntimeException("RI violated: cart contains a null item.");
            }
            if (seenProducts.contains(item.getProduct())) {
                throw new RuntimeException("RI violated: duplicate product found in cart: " + item.getProduct().getProductId());
            }
            seenProducts.add(item.getProduct());
        }
    }

    /**
     * create a new ShoppingCart.
     * @param pricingService service for calculating item prices
     * @param productCatalog service for managing products
     *                       (must not be null)
     */
    public ShoppingCart(PricingService pricingService, ProductCatalog productCatalog) {
        this.items = new ArrayList<>();
        this.pricingService = pricingService;
        this.productCatalog = productCatalog;
        checkRep();
    }

    /**
     * add a new item to the cart via its product ID.
     * If the product already exists in the cart, it will increase the quantity.
     * @param productId product ID of the item to add
     * @param quantity number of items to add
     *                 (must be greater than 0)
     */
    public void addItem(String productId, int quantity) throws ProductNotFoundException {
        Product p = productCatalog.findById(productId);

        for (CartItem item : items) {
            if (item.getProduct().equals(p)) {
                item.increaseQuantity(quantity);
                checkRep(); 
                return;
            }
        }
        items.add(new CartItem(p, quantity));
        checkRep(); 
    }

    /**
     * delete an item from the cart by its product ID.
     * If the item does not exist, nothing happens.
     * @param productId product ID of the item to remove
     *                 (if null, no action is taken)
     */
    public void removeItem(String productId) throws InvalidOperationException {
        
        CartItem itemToRemove = null;
        for (CartItem item : items) {
            if (item.getProduct().getProductId().equals(productId)) {
                itemToRemove = item;
                break;
            }
            throw new InvalidOperationException("Cannot remove item. product ID + " + productId + " not found in catalog.");
        }
        if (itemToRemove != null) {
            items.remove(itemToRemove);
        }
        checkRep(); 
    }

    /**
     * calculate the total price of all items in the cart.
     * This includes applying any applicable pricing strategies.
     * @return total price of items in the cart
     *         (must be non-negative)
     */
    public double getTotalPrice() {
        double total = 0.0;
        for (CartItem item : items) {
            total += pricingService.calculateItemPrice(item);
        }
        return total;
    }
    
    /**
     * @return number of items in the cart
     */
    public int getItemCount() { return items.size(); }
    
    /**
     * clear all items from the cart.
     * This will remove all items and reset the cart to an empty state.
     */
    public void clearCart() {
        items.clear();
        checkRep(); 
    }
}