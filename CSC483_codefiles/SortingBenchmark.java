package com.csc483.sorting;

import java.util.Arrays;
import java.util.Random;

/**
 * Runs an empirical study comparing InsertionSort, MergeSort, QuickSort,
 * and HeapSort across five data types and four input sizes.
 *
 * Usage:
 *   javac -d out src/com/csc483/sorting/*.java
 *   java -cp out com.csc483.sorting.SortingBenchmark
 */
public class SortingBenchmark {

    private static final int[] SIZES     = {100, 1_000, 10_000, 100_000};
    private static final int   RUNS      = 5;

    // -----------------------------------------------------------------------
    // Entry point
    // -----------------------------------------------------------------------
    public static void main(String[] args) {
        String[] dataTypes = {"Random", "Sorted", "Reverse", "Nearly Sorted", "Many Duplicates"};

        for (String dataType : dataTypes) {
            printHeader(dataType);
            printTableHeader();
            for (int size : SIZES) {
                runAndPrint("Insertion", size, dataType);
                runAndPrint("Merge",     size, dataType);
                runAndPrint("Quick",     size, dataType);
                runAndPrint("Heap",      size, dataType);
                System.out.println();
            }
        }
    }

    // -----------------------------------------------------------------------
    // Run RUNS times and print averaged results
    // -----------------------------------------------------------------------
    private static void runAndPrint(String algoName, int size, String dataType) {
        long totalTime  = 0;
        long totalComps = 0;
        long totalSwaps = 0;

        for (int run = 0; run < RUNS; run++) {
            int[] data = generateData(size, dataType, run);
            SortingAlgorithms.Stats stats = new SortingAlgorithms.Stats();

            long start = System.nanoTime();
            switch (algoName) {
                case "Insertion" -> SortingAlgorithms.insertionSort(data, stats);
                case "Merge"     -> SortingAlgorithms.mergeSort(data, stats);
                case "Quick"     -> SortingAlgorithms.quickSort(data, stats);
                case "Heap"      -> SortingAlgorithms.heapSort(data, stats);
            }
            totalTime  += System.nanoTime() - start;
            totalComps += stats.comparisons;
            totalSwaps += stats.swaps;

            // verify the array is actually sorted
            if (!isSorted(data)) {
                System.err.println("ERROR: " + algoName + " produced unsorted output!");
            }
        }

        double avgMs    = totalTime  / (RUNS * 1e6);
        long   avgComps = totalComps / RUNS;
        long   avgSwaps = totalSwaps / RUNS;

        System.out.printf("  %-12s  %,8d  %-9s  %,15d  %,12d%n",
                algoName, size,
                String.format("%.3f", avgMs),
                avgComps,
                avgSwaps);
    }

    // -----------------------------------------------------------------------
    // Data generators
    // -----------------------------------------------------------------------
    private static int[] generateData(int size, String type, int seed) {
        Random rng = new Random(seed);
        int[] arr  = new int[size];

        switch (type) {
            case "Random" -> {
                for (int i = 0; i < size; i++) arr[i] = rng.nextInt(size * 10);
            }
            case "Sorted" -> {
                for (int i = 0; i < size; i++) arr[i] = i;
            }
            case "Reverse" -> {
                for (int i = 0; i < size; i++) arr[i] = size - i;
            }
            case "Nearly Sorted" -> {
                for (int i = 0; i < size; i++) arr[i] = i;
                // swap about 10% of pairs to introduce disorder
                int swaps = Math.max(1, size / 10);
                for (int i = 0; i < swaps; i++) {
                    int a = rng.nextInt(size);
                    int b = rng.nextInt(size);
                    int tmp = arr[a]; arr[a] = arr[b]; arr[b] = tmp;
                }
            }
            case "Many Duplicates" -> {
                for (int i = 0; i < size; i++) arr[i] = rng.nextInt(10); // only 10 distinct values
            }
        }
        return arr;
    }

    private static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) return false;
        }
        return true;
    }

    // -----------------------------------------------------------------------
    // Formatting helpers
    // -----------------------------------------------------------------------
    private static void printHeader(String dataType) {
        System.out.println();
        System.out.println("================================================================");
        System.out.println("SORTING ALGORITHMS COMPARISON -- " + dataType.toUpperCase() + " DATA");
        System.out.println("================================================================");
    }

    private static void printTableHeader() {
        System.out.printf("  %-12s  %8s  %-9s  %15s  %12s%n",
                "Algorithm", "Size", "Time(ms)", "Comparisons", "Swaps");
        System.out.println("  " + "-".repeat(68));
    }
}
