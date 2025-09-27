package com.example.algorithms.select;

import com.example.algorithms.util.ArraysUtil;
import com.example.algorithms.util.Metrics;

import java.util.Arrays;

public final class DeterministicSelect {
    private DeterministicSelect() {}

    // returns kth smallest (0-based)
    public static int selectKth(int[] a, int k, Metrics m) {
        if (a == null || k < 0 || k >= a.length) throw new IllegalArgumentException();
        if (m == null) m = new Metrics();
        m.startTimer();
        int result = select(a, 0, a.length - 1, k, m);
        m.stopTimer();
        return result;
    }

    private static int select(int[] a, int lo, int hi, int k, Metrics m) {
        while (true) {
            if (lo == hi) return a[lo];
            int n = hi - lo + 1;
            if (n <= 10) {
                Arrays.sort(a, lo, hi + 1);
                return a[lo + k];
            }

            // move medians of groups of 5 to front
            int numMedians = 0;
            for (int i = lo; i <= hi; i += 5) {
                int subHi = Math.min(i + 4, hi);
                Arrays.sort(a, i, subHi + 1);
                int medianIdx = i + (subHi - i) / 2;
                swap(a, lo + numMedians, medianIdx);
                numMedians++;
            }

            // median of medians
            int mom = select(a, lo, lo + numMedians - 1, numMedians / 2, m);

            // partition around mom
            int pivotIndex = partitionAroundValue(a, lo, hi, mom, m);

            int leftSize = pivotIndex - lo;
            if (k == leftSize) return a[pivotIndex];
            else if (k < leftSize) hi = pivotIndex - 1;
            else { k = k - leftSize - 1; lo = pivotIndex + 1; }
        }
    }

    private static int partitionAroundValue(int[] a, int lo, int hi, int pivotValue, Metrics m) {
        int store = lo;
        // move elements < pivotValue to front
        for (int i = lo; i <= hi; i++) {
            if (m != null) m.incComparisons();
            if (a[i] < pivotValue) {
                swap(a, store++, i);
            }
        }
        // move elements == pivotValue next (to find pivot pos)
        int pivotPos = store;
        for (int i = store; i <= hi; i++) {
            if (m != null) m.incComparisons();
            if (a[i] == pivotValue) {
                swap(a, pivotPos, i);
                pivotPos++;
            }
        }
        // place pivot at first equal position
        return store; // one valid pivot index
    }

    private static void swap(int[] a, int i, int j) {
        int t = a[i]; a[i] = a[j]; a[j] = t;
    }
}
