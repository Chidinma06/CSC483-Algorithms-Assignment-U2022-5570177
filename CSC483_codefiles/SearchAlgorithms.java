package com.csc483.search;

import java.util.HashMap;
import java.util.Map;

/**
 * Provides search methods for the TechMart product catalog.
 *
 * Sequential search: O(n) -- scans left to right, no precondition.
 * Binary search:    O(log n) -- requires array sorted by productId.
 * Name search:      O(1) average -- uses a HashMap index built at construction.
 */
public class SearchAlgorithms {

    // HashMap index: productName (lowercase) -> Product, for O(1) name lookup
    private final Map<String, Product> nameIndex = new HashMap<>();

    /** Builds a name index from an existing product array. */
    public void buildNameIndex(Product[] products) {
        if (products == null) return;
        nameIndex.clear();
        for (Product p : products) {
            if (p != null) {
                nameIndex.put(p.getProductName().toLowerCase(), p);
            }
        }
    }

    // -----------------------------------------------------------------------
    // Sequential search by ID
    // -----------------------------------------------------------------------

    /**
     * Scans the array from index 0 and returns the first product whose ID matches.
     * Best case O(1), worst case O(n).
     *
     * @param products  array of products (may be unsorted)
     * @param targetId  the product ID to find
     * @return matching Product or null if not found
     */
    public static Product sequentialSearchById(Product[] products, int targetId) {
        if (products == null) return null;
        for (Product p : products) {
            if (p != null && p.getProductId() == targetId) {
                return p;
            }
        }
        return null;
    }

    // -----------------------------------------------------------------------
    // Binary search by ID
    // -----------------------------------------------------------------------

    /**
     * Performs binary search on an array sorted in ascending order by productId.
     * Runs in O(log n) time.
     *
     * Precondition: products must be sorted by productId (ascending).
     *
     * @param products  sorted array of products
     * @param targetId  the product ID to find
     * @return matching Product or null if not found
     */
    public static Product binarySearchById(Product[] products, int targetId) {
        if (products == null) return null;
        int low = 0;
        int high = products.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;   // avoids integer overflow
            if (products[mid] == null) {
                high = mid - 1;
                continue;
            }
            int cmp = Integer.compare(products[mid].getProductId(), targetId);
            if (cmp == 0)  return products[mid]; // found
            if (cmp < 0)   low  = mid + 1;       // target is in right half
            else           high = mid - 1;        // target is in left half
        }
        return null; // not found
    }

    // -----------------------------------------------------------------------
    // Sequential search by name
    // -----------------------------------------------------------------------

    /**
     * Case-insensitive sequential search by product name.
     * O(n) time -- names are not sorted.
     *
     * @param products    array of products
     * @param targetName  name to find (case-insensitive)
     * @return matching Product or null
     */
    public static Product searchByName(Product[] products, String targetName) {
        if (products == null || targetName == null) return null;
        String lower = targetName.toLowerCase();
        for (Product p : products) {
            if (p != null && p.getProductName().toLowerCase().equals(lower)) {
                return p;
            }
        }
        return null;
    }

    // -----------------------------------------------------------------------
    // HashMap-based name lookup (part of hybrid approach)
    // -----------------------------------------------------------------------

    /**
     * Looks up a product by name in the pre-built HashMap index.
     * Average O(1), worst case O(n) due to hash collisions.
     *
     * @param targetName  name to look up
     * @return matching Product or null
     */
    public Product hybridSearchByName(String targetName) {
        if (targetName == null) return null;
        return nameIndex.get(targetName.toLowerCase());
    }

    // -----------------------------------------------------------------------
    // Insert with sorted order maintained (for binary search compatibility)
    // -----------------------------------------------------------------------

    /**
     * Inserts a new product into a sorted array while keeping the sorted order.
     * Shifts elements right to make room, giving O(n) time per insert.
     * The last element in the array is overwritten; the caller should ensure
     * the array has enough capacity.
     *
     * @param products    sorted array with at least one null slot at the end
     * @param newProduct  product to insert
     */
    public void addProduct(Product[] products, Product newProduct) {
        if (products == null || newProduct == null) return;

        // find the insertion position (first element greater than newProduct)
        int insertPos = products.length - 1;
        for (int i = 0; i < products.length; i++) {
            if (products[i] == null || products[i].getProductId() > newProduct.getProductId()) {
                insertPos = i;
                break;
            }
        }

        // shift elements right to make room
        for (int i = products.length - 1; i > insertPos; i--) {
            products[i] = products[i - 1];
        }
        products[insertPos] = newProduct;

        // keep name index in sync
        nameIndex.put(newProduct.getProductName().toLowerCase(), newProduct);
    }
}
