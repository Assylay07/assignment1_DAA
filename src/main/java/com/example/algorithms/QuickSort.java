package com.example.algorithms;

import com.example.algorithms.util.ArraysUtil;
import com.example.algorithms.util.Metrics;

import java.util.Random;

public final class QuickSort {
    private static final Random RNG = new Random();
    private static final int CUTOFF = 16;

    private QuickSort() {}

    public static void sort(int[] a, Metrics m) {
        if (a == null || a.length < 2) return;
        if (m == null) m = new Metrics();
        m.startTimer();
        ArraysUtil.shuffle(a, RNG); // randomize
        quickSort(a, 0, a.length - 1, m);
        m.stopTimer();
    }

    private static void quickSort(int[] a, int lo, int hi, Metrics m) {
        while (lo < hi) {
            m.enter();
            try {
                if (hi - lo + 1 <= CUTOFF) {
                    ArraysUtil.insertionSort(a, lo, hi, m);
                    return;
                }
                int pivotIndex = partition(a, lo, hi, m);
                int leftSize = pivotIndex - lo;
                int rightSize = hi - pivotIndex;
                if (leftSize < rightSize) {
                    quickSort(a, lo, pivotIndex - 1, m);
                    lo = pivotIndex + 1; // tail on right
                } else {
                    quickSort(a, pivotIndex + 1, hi, m);
                    hi = pivotIndex - 1; // tail on left
                }
            } finally {
                m.exit();
            }
        }
    }

    private static int partition(int[] a, int lo, int hi, Metrics m) {
        // pick random pivot index to be robust (but we already shuffled; still pick)
        int pivotIdx = lo + RNG.nextInt(hi - lo + 1);
        ArraysUtil.swap(a, pivotIdx, hi);
        int pivot = a[hi];
        int i = lo;
        for (int j = lo; j < hi; j++) {
            if (m != null) m.incComparisons();
            if (a[j] <= pivot) {
                ArraysUtil.swap(a, i, j);
                i++;
            }
        }
        ArraysUtil.swap(a, i, hi);
        return i;
    }
}
