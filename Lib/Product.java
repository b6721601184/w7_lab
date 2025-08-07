package Lib;

/**
 * immutable class representing a product in the system.
 * Each product has a unique ID, a name, and a price.
 */
public final class Product {
    private final String productId;
    private final String productName;
    private final double price;

    // Rep Invariant (RI):
    //  - productId and productName are not null or blank.
    //  - price >= 0.
    //
    // Abstraction Function (AF):
    //  - AF(productId, productName, price) = A product with the given ID, name, and price.

    /**
     * check rep invariant
     * This method checks the representation invariant of the Product class.
     */
    private void checkRep() {
        if (productId == null || productId.isBlank()) {
            throw new RuntimeException("RI violated: productId cannot be blank.");
        }
        if (productName == null || productName.isBlank()) {
            throw new RuntimeException("RI violated: productName cannot be blank.");
        }
        if (price < 0) {
            throw new RuntimeException("RI violated: price cannot be negative.");
        }
    }

    /**
     * Constructor for Product.
     * Initializes a product with the given ID, name, and price.
     * @param productId product ID, must not be null or blank
     * @param productName product name, must not be null or blank
     * @param price price of the product, must be non-negative
     * @throws IllegalArgumentException if any of the parameters are invalid
     */
    public Product(String productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        checkRep(); 
    }

    /**
     * @return product ID
     */
    public String getProductId() { return productId; }
    
    /**
     * @return name of the product
     */
    public String getProductName() { return productName; }

    /**
     * @return price of the product
     */
    public double getPrice() { return price; }

    /**
     * compare this product with another object for equality.
     * Two products are considered equal if their product IDs are the same.
     * @param obj object to compare with
     * @return true if the object is a Product with the same productId, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Product product = (Product) obj;
        return productId.equals(product.productId);
    }

    /**
     * create a hash code for the product based on its productId.
     * @return hash code of the product
     */
    @Override
    public int hashCode() {
        return productId.hashCode();
    }
}