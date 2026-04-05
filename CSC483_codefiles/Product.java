package com.csc483.search;

/**
 * Represents a product in the TechMart catalog.
 * Used as the base data unit for all search operations.
 */
public class Product implements Comparable<Product> {

    private int productId;
    private String productName;
    private String category;
    private double price;
    private int stockQuantity;

    public Product(int productId, String productName, String category,
                   double price, int stockQuantity) {
        if (productId <= 0) throw new IllegalArgumentException("Product ID must be positive");
        if (productName == null || productName.isBlank()) throw new IllegalArgumentException("Product name cannot be blank");
        if (price < 0) throw new IllegalArgumentException("Price cannot be negative");
        if (stockQuantity < 0) throw new IllegalArgumentException("Stock cannot be negative");

        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    // Getters
    public int getProductId()      { return productId; }
    public String getProductName() { return productName; }
    public String getCategory()    { return category; }
    public double getPrice()       { return price; }
    public int getStockQuantity()  { return stockQuantity; }

    // Setters
    public void setPrice(double price) {
        if (price < 0) throw new IllegalArgumentException("Price cannot be negative");
        this.price = price;
    }
    public void setStockQuantity(int qty) {
        if (qty < 0) throw new IllegalArgumentException("Stock cannot be negative");
        this.stockQuantity = qty;
    }

    /** Natural ordering is by productId, enabling binary search on sorted arrays. */
    @Override
    public int compareTo(Product other) {
        return Integer.compare(this.productId, other.productId);
    }

    @Override
    public String toString() {
        return String.format("Product{id=%d, name='%s', category='%s', price=%.2f, stock=%d}",
                productId, productName, category, price, stockQuantity);
    }
}
