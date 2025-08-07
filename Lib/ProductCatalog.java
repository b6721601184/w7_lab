package Lib;
import java.util.ArrayList ;

/**
 * this class represents a catalog of products.
 * It allows adding products and searching for them by their ID.
 */
public class ProductCatalog {
    private ArrayList<Product> products = new ArrayList<>();

    // RI: products list is not null, contains no null elements, and no duplicate products.
    // AF: AF(products) = A catalog of all available products.

    private void checkRep() {
        if (products == null) {
            throw new RuntimeException("RI violated: products list cannot be null.");
        }
        // Check for duplicate products
        for (int i = 0; i < products.size(); i++) {
            for (int j = i + 1; j < products.size(); j++) {
                if (products.get(i).equals(products.get(j))) {
                    throw new RuntimeException("RI violated: catalog contains duplicate products.");
                }
            }
        }
    }

    public ProductCatalog() {
        checkRep();
    }

    /**
     * add a product to the catalog.
     * @param product the product to add
     */
    public void addProduct(Product product) {
        if (product != null && !products.contains(product)) {
            products.add(product);
        }
        checkRep();
    }

    /**
     * find a product by its ID.
     * @param productId product ID to search for
     * @return the product with the given ID, or null if not found
     */
    public Product findById(String productId) throws ProductNotFoundException {
        for (Product p : products) {
            if (p.getProductId().equals(productId)) {
                return p;
            }
        }
        throw new ProductNotFoundException("Product with ID '" + productId + "' not found in catalog."); 
    }
}
