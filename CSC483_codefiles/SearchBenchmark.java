package com.csc483.search;

/**
 * Benchmarks sequential vs binary search across best, average, and worst cases.
 * Prints a formatted comparison table to stdout.
 *
 * Usage:
 *   javac -d out src/com/csc483/search/*.java
 *   java -cp out com.csc483.search.SearchBenchmark
 */
public class SearchBenchmark {

    private static final int N         = 100_000;
    private static final int RUNS      = 5;   // average over this many runs

    public static void main(String[] args) {

        System.out.println("Generating dataset...");
        Product[] products = DataGenerator.generateSortedProducts(N);

        // IDs for test cases
        int bestCaseId    = DataGenerator.getIdAt(products, 0);           // first element
        int midCaseId     = DataGenerator.getIdAt(products, N / 2);       // middle element
        int worstCaseId   = 200_001;                                       // not in array

        // ---------- Sequential Search ----------
        double seqBest    = measureSeq(products, bestCaseId);
        double seqAvg     = measureSeq(products, midCaseId);
        double seqWorst   = measureSeq(products, worstCaseId);

        // ---------- Binary Search ----------
        double binBest    = measureBin(products, midCaseId);   // middle = immediate hit
        double binAvg     = measureBin(products, midCaseId);
        double binWorst   = measureBin(products, worstCaseId);

        // ---------- Hybrid Name Search ----------
        SearchAlgorithms algo = new SearchAlgorithms();
        algo.buildNameIndex(products);
        String targetName = products[N / 2].getProductName();

        long start = System.nanoTime();
        for (int i = 0; i < RUNS; i++) algo.hybridSearchByName(targetName);
        double hybridSearch = (System.nanoTime() - start) / (RUNS * 1e6);

        // insert timing: expand array by 1 and insert a new product
        Product[] expanded = java.util.Arrays.copyOf(products, N + 1);
        Product newProd = new Product(200_002, "New Device 1", "Accessories", 99.99, 10);
        start = System.nanoTime();
        for (int i = 0; i < RUNS; i++) {
            Product[] copy = java.util.Arrays.copyOf(expanded, N + 1);
            algo.addProduct(copy, newProd);
        }
        double hybridInsert = (System.nanoTime() - start) / (RUNS * 1e6);

        double improvement = seqAvg / binAvg;

        // ---------- Print results ----------
        System.out.println();
        System.out.println("================================================================");
        System.out.printf("TECHMART SEARCH PERFORMANCE ANALYSIS (n = %,d products)%n", N);
        System.out.println("================================================================");
        System.out.println();
        System.out.println("SEQUENTIAL SEARCH:");
        System.out.printf("  Best Case  (ID at position 0):  %.3f ms%n", seqBest);
        System.out.printf("  Average Case (middle element):   %.3f ms%n", seqAvg);
        System.out.printf("  Worst Case (ID not found):       %.3f ms%n", seqWorst);
        System.out.println();
        System.out.println("BINARY SEARCH:");
        System.out.printf("  Best Case  (ID at midpoint):    %.3f ms%n", binBest);
        System.out.printf("  Average Case (middle element):   %.3f ms%n", binAvg);
        System.out.printf("  Worst Case (ID not found):       %.3f ms%n", binWorst);
        System.out.println();
        System.out.printf("PERFORMANCE IMPROVEMENT: Binary search is ~%.0fx faster on average%n",
                improvement);
        System.out.println();
        System.out.println("HYBRID NAME SEARCH:");
        System.out.printf("  Average search time: %.3f ms%n", hybridSearch);
        System.out.printf("  Average insert time: %.3f ms%n", hybridInsert);
        System.out.println("================================================================");
    }

    private static double measureSeq(Product[] products, int id) {
        long start = System.nanoTime();
        for (int i = 0; i < RUNS; i++) SearchAlgorithms.sequentialSearchById(products, id);
        return (System.nanoTime() - start) / (RUNS * 1e6);
    }

    private static double measureBin(Product[] products, int id) {
        long start = System.nanoTime();
        for (int i = 0; i < RUNS; i++) SearchAlgorithms.binarySearchById(products, id);
        return (System.nanoTime() - start) / (RUNS * 1e6);
    }
}
