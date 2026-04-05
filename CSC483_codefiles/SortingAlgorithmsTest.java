package com.csc483.sorting;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Arrays;
import java.util.Random;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for SortingAlgorithms.
 * Each algorithm is tested against empty, single-element, already-sorted,
 * reverse-sorted, random, and duplicate-heavy arrays.
 */
class SortingAlgorithmsTest {

    // -----------------------------------------------------------------------
    // Shared test arrays
    // -----------------------------------------------------------------------
    static Stream<int[]> testArrays() {
        Random rng = new Random(0);
        int[] random1000 = new int[1000];
        for (int i = 0; i < 1000; i++) random1000[i] = rng.nextInt(10000);

        return Stream.of(
            new int[]{},                          // empty
            new int[]{42},                        // single element
            new int[]{1, 2, 3, 4, 5},             // already sorted
            new int[]{5, 4, 3, 2, 1},             // reverse sorted
            new int[]{3, 1, 4, 1, 5, 9, 2, 6},   // small random with duplicates
            random1000                             // large random
        );
    }

    private boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) if (arr[i] < arr[i - 1]) return false;
        return true;
    }

    // -----------------------------------------------------------------------
    // Insertion Sort
    // -----------------------------------------------------------------------
    @ParameterizedTest
    @MethodSource("testArrays")
    void insertionSort_producesCorrectOrder(int[] input) {
        int[] expected = input.clone();
        Arrays.sort(expected);

        SortingAlgorithms.Stats stats = new SortingAlgorithms.Stats();
        SortingAlgorithms.insertionSort(input, stats);
        assertArrayEquals(expected, input);
    }

    @Test
    void insertionSort_tracksComparisons() {
        int[] arr = {5, 3, 1, 4, 2};
        SortingAlgorithms.Stats stats = new SortingAlgorithms.Stats();
        SortingAlgorithms.insertionSort(arr, stats);
        assertTrue(stats.comparisons > 0);
    }

    // -----------------------------------------------------------------------
    // Merge Sort
    // -----------------------------------------------------------------------
    @ParameterizedTest
    @MethodSource("testArrays")
    void mergeSort_producesCorrectOrder(int[] input) {
        int[] expected = input.clone();
        Arrays.sort(expected);

        SortingAlgorithms.Stats stats = new SortingAlgorithms.Stats();
        SortingAlgorithms.mergeSort(input, stats);
        assertArrayEquals(expected, input);
    }

    @Test
    void mergeSort_comparisonsWithinBound() {
        // for n = 1000, comparisons should be roughly <= n * log2(n) * 2
        int n = 1000;
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = n - i; // reverse sorted (worst case)
        SortingAlgorithms.Stats stats = new SortingAlgorithms.Stats();
        SortingAlgorithms.mergeSort(arr, stats);
        long upperBound = (long) (n * Math.ceil(Math.log(n) / Math.log(2)) * 2);
        assertTrue(stats.comparisons <= upperBound,
                "Comparisons " + stats.comparisons + " exceeded " + upperBound);
    }

    // -----------------------------------------------------------------------
    // Quick Sort
    // -----------------------------------------------------------------------
    @ParameterizedTest
    @MethodSource("testArrays")
    void quickSort_producesCorrectOrder(int[] input) {
        int[] expected = input.clone();
        Arrays.sort(expected);

        SortingAlgorithms.Stats stats = new SortingAlgorithms.Stats();
        SortingAlgorithms.quickSort(input, stats);
        assertArrayEquals(expected, input);
    }

    // -----------------------------------------------------------------------
    // Heap Sort
    // -----------------------------------------------------------------------
    @ParameterizedTest
    @MethodSource("testArrays")
    void heapSort_producesCorrectOrder(int[] input) {
        int[] expected = input.clone();
        Arrays.sort(expected);

        SortingAlgorithms.Stats stats = new SortingAlgorithms.Stats();
        SortingAlgorithms.heapSort(input, stats);
        assertArrayEquals(expected, input);
    }

    @Test
    void heapSort_allDuplicates() {
        int[] arr = {7, 7, 7, 7, 7};
        SortingAlgorithms.Stats stats = new SortingAlgorithms.Stats();
        SortingAlgorithms.heapSort(arr, stats);
        for (int v : arr) assertEquals(7, v);
    }
}
