package Lib;

/**
 * Mutable class representing an item in a shopping cart.
 */
public class CartItem {
    private final Product product;
    private int quantity;

    // Rep Invariant (RI):
    //  - product is not null.
    //  - quantity > 0.
    //
    // Abstraction Function (AF):
    //  - AF(product, quantity) = An item in a shopping cart for the given `product`
    //    with the specified `quantity`.

    /**
     * check rep invariant
     */
    private void checkRep() {
        if (product == null) {
            throw new RuntimeException("RI violated: product cannot be null.");
        }
        if (quantity <= 0) {
            throw new RuntimeException("RI violated: quantity must be positive.");
        }
    }

    /**
     * Constructor for CartItem.
     * @param product items in cart
     * @param quantity items quantity must not be less than 1
     */
    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
        checkRep();
    }

    /**
     * @return product in this cart item
     */
    public Product getProduct() { return product; }
    
    /**
     * @return number of items in this cart item
     *         (must be greater than 0)
     */
    public int getQuantity() { return quantity; }

    /**
     * add more items to this cart item
     * @param amount number of items to add
     *               (must be greater than 0)
     */
    public void increaseQuantity(int amount) {
        if (amount > 0) {
            this.quantity += amount;
        }
        checkRep(); 
    }
}