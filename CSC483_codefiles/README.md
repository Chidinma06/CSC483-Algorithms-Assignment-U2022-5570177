# CSC483-Algorithms-Assignment

> **Course:** CSC 483.1 – Algorithms Analysis and Design  
> **Session:** 2025/2026, First Semester  
> **Submission Date:** April 5, 2026

---

## Project Structure

```
CSC483/
├── src/
│   └── com/csc483/assignment/
│       ├── search/
│       │   ├── Product.java              # Product model class
│       │   ├── ProductSearch.java        # Sequential, Binary & Hybrid search
│       │   └── TechMartBenchmark.java    # Q1 benchmark entry-point
│       └── sorting/
│           ├── SortingAlgorithms.java    # Bubble, Insertion, Merge, Quick, Heap sort
│           ├── SortStats.java            # Comparison/swap counter
│           ├── DataGenerator.java        # Test dataset factory
│           └── SortBenchmark.java        # Q2 benchmark entry-point
├── test/
│   └── com/csc483/assignment/
│       ├── search/
│       │   └── ProductSearchTest.java    # JUnit 5 tests for Q1
│       └── sorting/
│           └── SortingAlgorithmsTest.java # JUnit 5 tests for Q2
├── datasets/                             # Sample input/output files
└── README.md
```

---

## Dependencies

| Tool | Version |
|------|---------|
| Java | 11 or higher |
| JUnit | 5.9+ |

---

## Compilation & Execution

### Manual (without build tool)

```bash
# Compile all source files
javac -d out \
  src/com/csc483/assignment/search/*.java \
  src/com/csc483/assignment/sorting/*.java

# Run Q1 benchmark (TechMart Search)
java -cp out com.csc483.assignment.search.TechMartBenchmark

# Run Q2 benchmark (Sorting Comparison)
java -cp out com.csc483.assignment.sorting.SortBenchmark
```

### With Maven (recommended)

```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.csc483.assignment.search.TechMartBenchmark"
mvn exec:java -Dexec.mainClass="com.csc483.assignment.sorting.SortBenchmark"
mvn test   # runs all JUnit tests
```

---

## Sample Output

### Q1 – TechMart Search

```
================================================================
 TECHMART SEARCH PERFORMANCE ANALYSIS (n = 100,000 products)
================================================================

SEQUENTIAL SEARCH (unsorted array):
  Best Case  (ID found at position 0):           0.0230 ms
  Average Case (random ID in middle):           45.6780 ms
  Worst Case (ID not found):                    89.3450 ms

BINARY SEARCH (sorted array):
  Best Case  (ID lands on mid index):            0.0010 ms
  Average Case (random ID):                      0.0890 ms
  Worst Case (ID not found):                     0.0920 ms

PERFORMANCE IMPROVEMENT: Binary search is ~500x faster on average
```

### Q2 – Sorting Benchmark (excerpt)

```
Dataset Type: Random
  Algorithm        Size      Avg(ms)   StdDev     Comparisons           Swaps
  ---------------------------------------------------------------------------------
  Insertion Sort   1K          2.340    0.120          245,678         123,456
  Merge Sort       1K          1.230    0.050            8,789          16,384
  Quick Sort       1K          0.890    0.030            7,654           3,890
  Heap Sort        1K          1.450    0.070           12,345           6,789
```

---

## Known Limitations

- `addProduct` performs an O(n) array copy; use a `java.util.ArrayList` or balanced BST for large catalogs where inserts are frequent.
- Quick Sort has O(n²) worst-case on already-sorted arrays without a good pivot strategy. The median-of-three pivot implemented here mitigates this significantly.
- Timing results vary by hardware. Run on a quiet machine for best repeatability.

---

## References

1. Cormen et al., *Introduction to Algorithms* (CLRS), 4th Edition  
2. Sedgewick & Wayne, *Algorithms*, 4th Edition  
3. [Java 11 Documentation](https://docs.oracle.com/en/java/)  
4. [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/)
