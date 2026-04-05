package com.csc483.search;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

/**
 * Generates random product datasets for benchmarking.
 */
public class DataGenerator {

    private static final String[] CATEGORIES = {
        "Laptops", "Smartphones", "Tablets", "Monitors", "Keyboards",
        "Mice", "Headphones", "Cameras", "Printers", "Accessories"
    };

    private static final String[] ADJECTIVES = {
        "Pro", "Ultra", "Max", "Plus", "Mini", "Lite", "Elite", "Smart"
    };

    private static final String[] NOUNS = {
        "Laptop", "Phone", "Tablet", "Screen", "Keyboard",
        "Mouse", "Headset", "Camera", "Printer", "Hub"
    };

    /**
     * Generates an array of n products with unique IDs chosen randomly
     * from the range [1, 200000], sorted ascending by ID.
     */
    public static Product[] generateSortedProducts(int n) {
        Random rng = new Random(42); // fixed seed for reproducibility
        Set<Integer> usedIds = new HashSet<>();
        Product[] products = new Product[n];

        for (int i = 0; i < n; i++) {
            int id;
            do { id = rng.nextInt(200_000) + 1; } while (usedIds.contains(id));
            usedIds.add(id);

            String name = ADJECTIVES[rng.nextInt(ADJECTIVES.length)]
                        + " " + NOUNS[rng.nextInt(NOUNS.length)]
                        + " " + (i + 1);
            String category = CATEGORIES[rng.nextInt(CATEGORIES.length)];
            double price    = 10.0 + rng.nextDouble() * 1990.0;
            int stock       = rng.nextInt(500);

            products[i] = new Product(id, name, category,
                                      Math.round(price * 100.0) / 100.0, stock);
        }

        // sort by productId so binary search works
        Arrays.sort(products);
        return products;
    }

    /** Returns the product at a given index, useful for grabbing known IDs. */
    public static int getIdAt(Product[] products, int index) {
        return products[index].getProductId();
    }
}
