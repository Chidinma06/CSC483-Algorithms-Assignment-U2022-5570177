package com.csc483.sorting;

/**
 * Four sorting algorithm implementations for the CSC 483 empirical study.
 *
 * Each method sorts an int[] in ascending order in-place (except MergeSort,
 * which uses O(n) auxiliary space internally).
 *
 * Comparison and swap counts are tracked per sort call through the Stats class.
 */
public class SortingAlgorithms {

    // -----------------------------------------------------------------------
    // Stats: tracks comparisons and swaps per sort invocation
    // -----------------------------------------------------------------------
    public static class Stats {
        public long comparisons = 0;
        public long swaps       = 0;

        @Override
        public String toString() {
            return String.format("comparisons=%,d  swaps=%,d", comparisons, swaps);
        }
    }

    // -----------------------------------------------------------------------
    // Insertion Sort -- O(n^2) average/worst, O(n) best (already sorted)
    // -----------------------------------------------------------------------

    /**
     * Sorts arr[] using insertion sort.
     * Efficient for small or nearly-sorted arrays.
     *
     * @param arr    array to sort (modified in place)
     * @param stats  receives comparison and swap counts
     */
    public static void insertionSort(int[] arr, Stats stats) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j   = i - 1;
            while (j >= 0) {
                stats.comparisons++;
                if (arr[j] <= key) break;
                arr[j + 1] = arr[j];   // shift right (counts as a swap)
                stats.swaps++;
                j--;
            }
            arr[j + 1] = key;
        }
    }

    // -----------------------------------------------------------------------
    // Merge Sort -- O(n log n) in all cases, stable, O(n) extra space
    // -----------------------------------------------------------------------

    /**
     * Sorts arr[] using merge sort (top-down recursive).
     *
     * @param arr    array to sort (modified in place)
     * @param stats  receives comparison counts (no in-place swaps, so swaps = 0)
     */
    public static void mergeSort(int[] arr, Stats stats) {
        if (arr.length < 2) return;
        mergeSortHelper(arr, 0, arr.length - 1, stats);
    }

    private static void mergeSortHelper(int[] arr, int left, int right, Stats stats) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSortHelper(arr, left,    mid,   stats);
        mergeSortHelper(arr, mid + 1, right, stats);
        merge(arr, left, mid, right, stats);
    }

    private static void merge(int[] arr, int left, int mid, int right, Stats stats) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];
        System.arraycopy(arr, left,      L, 0, n1);
        System.arraycopy(arr, mid + 1,   R, 0, n2);

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            stats.comparisons++;
            if (L[i] <= R[j]) { arr[k++] = L[i++]; }
            else               { arr[k++] = R[j++]; }
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    // -----------------------------------------------------------------------
    // Quick Sort -- O(n log n) average, O(n^2) worst, O(log n) stack space
    // -----------------------------------------------------------------------

    /**
     * Sorts arr[] using quicksort with the median-of-three pivot strategy
     * to reduce worst-case probability on sorted/reverse-sorted data.
     *
     * @param arr    array to sort (modified in place)
     * @param stats  receives comparison and swap counts
     */
    public static void quickSort(int[] arr, Stats stats) {
        if (arr.length < 2) return;
        quickSortHelper(arr, 0, arr.length - 1, stats);
    }

    private static void quickSortHelper(int[] arr, int low, int high, Stats stats) {
        if (low >= high) return;
        int pivotIndex = partition(arr, low, high, stats);
        quickSortHelper(arr, low,           pivotIndex - 1, stats);
        quickSortHelper(arr, pivotIndex + 1, high,          stats);
    }

    private static int partition(int[] arr, int low, int high, Stats stats) {
        // median-of-three pivot
        int mid = low + (high - low) / 2;
        if (arr[low] > arr[mid])  { swap(arr, low,  mid);  stats.swaps++; }
        if (arr[low] > arr[high]) { swap(arr, low,  high); stats.swaps++; }
        if (arr[mid] > arr[high]) { swap(arr, mid,  high); stats.swaps++; }
        // arr[mid] is now the median; move pivot to high-1
        swap(arr, mid, high - 1);
        stats.swaps++;
        int pivot = arr[high - 1];

        int i = low, j = high - 1;
        while (true) {
            stats.comparisons++;
            while (arr[++i] < pivot) { stats.comparisons++; }
            stats.comparisons++;
            while (j > low && arr[--j] > pivot) { stats.comparisons++; }
            if (i >= j) break;
            swap(arr, i, j);
            stats.swaps++;
        }
        swap(arr, i, high - 1);
        stats.swaps++;
        return i;
    }

    // -----------------------------------------------------------------------
    // Heap Sort -- O(n log n) in all cases, in-place, not stable
    // -----------------------------------------------------------------------

    /**
     * Sorts arr[] using heap sort (max-heap based).
     *
     * @param arr    array to sort (modified in place)
     * @param stats  receives comparison and swap counts
     */
    public static void heapSort(int[] arr, Stats stats) {
        int n = arr.length;

        // build max-heap (heapify bottom-up)
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i, stats);
        }

        // extract elements one by one from the heap
        for (int i = n - 1; i > 0; i--) {
            swap(arr, 0, i);
            stats.swaps++;
            heapify(arr, i, 0, stats);
        }
    }

    private static void heapify(int[] arr, int n, int root, Stats stats) {
        int largest = root;
        int left    = 2 * root + 1;
        int right   = 2 * root + 2;

        stats.comparisons++;
        if (left < n && arr[left] > arr[largest]) largest = left;

        stats.comparisons++;
        if (right < n && arr[right] > arr[largest]) largest = right;

        if (largest != root) {
            swap(arr, root, largest);
            stats.swaps++;
            heapify(arr, n, largest, stats);
        }
    }

    // -----------------------------------------------------------------------
    // Utility
    // -----------------------------------------------------------------------
    private static void swap(int[] arr, int i, int j) {
        int tmp  = arr[i];
        arr[i]   = arr[j];
        arr[j]   = tmp;
    }
}
