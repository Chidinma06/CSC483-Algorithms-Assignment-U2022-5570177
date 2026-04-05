package com.csc483.search;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for SearchAlgorithms.
 * Covers normal, edge, and null-input cases.
 */
class SearchAlgorithmsTest {

    private Product[] products;
    private SearchAlgorithms algo;

    @BeforeEach
    void setUp() {
        // small sorted array for deterministic tests
        products = new Product[]{
            new Product(10, "Alpha Device",  "Laptops",  499.99, 5),
            new Product(20, "Beta Device",   "Monitors", 299.99, 3),
            new Product(30, "Gamma Device",  "Tablets",  199.99, 10),
            new Product(40, "Delta Device",  "Phones",   799.99, 2),
            new Product(50, "Epsilon Device","Cameras",  999.99, 1),
        };
        algo = new SearchAlgorithms();
        algo.buildNameIndex(products);
    }

    // --- Sequential search ---

    @Test
    void seqSearch_findsFirstElement() {
        Product p = SearchAlgorithms.sequentialSearchById(products, 10);
        assertNotNull(p);
        assertEquals(10, p.getProductId());
    }

    @Test
    void seqSearch_findsLastElement() {
        Product p = SearchAlgorithms.sequentialSearchById(products, 50);
        assertNotNull(p);
        assertEquals(50, p.getProductId());
    }

    @Test
    void seqSearch_returnsNullForMissingId() {
        assertNull(SearchAlgorithms.sequentialSearchById(products, 99));
    }

    @Test
    void seqSearch_handlesNullArray() {
        assertNull(SearchAlgorithms.sequentialSearchById(null, 10));
    }

    // --- Binary search ---

    @Test
    void binSearch_findsMidElement() {
        Product p = SearchAlgorithms.binarySearchById(products, 30);
        assertNotNull(p);
        assertEquals(30, p.getProductId());
    }

    @Test
    void binSearch_findsFirstElement() {
        Product p = SearchAlgorithms.binarySearchById(products, 10);
        assertNotNull(p);
    }

    @Test
    void binSearch_findsLastElement() {
        Product p = SearchAlgorithms.binarySearchById(products, 50);
        assertNotNull(p);
    }

    @Test
    void binSearch_returnsNullForMissingId() {
        assertNull(SearchAlgorithms.binarySearchById(products, 25));
    }

    @Test
    void binSearch_handlesNullArray() {
        assertNull(SearchAlgorithms.binarySearchById(null, 10));
    }

    @Test
    void binSearch_singleElementArray_found() {
        Product[] single = { new Product(7, "Solo", "Accessories", 9.99, 1) };
        assertNotNull(SearchAlgorithms.binarySearchById(single, 7));
    }

    @Test
    void binSearch_singleElementArray_notFound() {
        Product[] single = { new Product(7, "Solo", "Accessories", 9.99, 1) };
        assertNull(SearchAlgorithms.binarySearchById(single, 99));
    }

    // --- Name search ---

    @Test
    void nameSearch_caseInsensitive() {
        Product p = SearchAlgorithms.searchByName(products, "ALPHA DEVICE");
        assertNotNull(p);
        assertEquals(10, p.getProductId());
    }

    @Test
    void nameSearch_returnsNullForUnknown() {
        assertNull(SearchAlgorithms.searchByName(products, "Unknown Product"));
    }

    @Test
    void nameSearch_handlesNullName() {
        assertNull(SearchAlgorithms.searchByName(products, null));
    }

    // --- Hybrid search ---

    @Test
    void hybridSearch_findsProductByName() {
        Product p = algo.hybridSearchByName("gamma device");
        assertNotNull(p);
        assertEquals(30, p.getProductId());
    }

    @Test
    void hybridSearch_returnsNullForUnknown() {
        assertNull(algo.hybridSearchByName("nonexistent"));
    }

    // --- addProduct ---

    @Test
    void addProduct_maintainsSortedOrder() {
        // create array with one extra null slot
        Product[] expanded = new Product[products.length + 1];
        System.arraycopy(products, 0, expanded, 0, products.length);

        Product newP = new Product(25, "New Device", "Accessories", 149.99, 7);
        algo.addProduct(expanded, newP);

        // check sorted order
        for (int i = 1; i < expanded.length; i++) {
            if (expanded[i] != null && expanded[i - 1] != null) {
                assertTrue(expanded[i - 1].getProductId() <= expanded[i].getProductId());
            }
        }
    }

    // --- Product validation ---

    @Test
    void product_rejectsNegativePrice() {
        assertThrows(IllegalArgumentException.class,
                () -> new Product(1, "Bad Product", "Cat", -1.0, 0));
    }

    @Test
    void product_rejectsBlankName() {
        assertThrows(IllegalArgumentException.class,
                () -> new Product(1, "  ", "Cat", 10.0, 0));
    }
}
