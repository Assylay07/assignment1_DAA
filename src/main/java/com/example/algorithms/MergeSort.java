package com.example.algorithms;

import com.example.algorithms.util.ArraysUtil;
import com.example.algorithms.util.Metrics;

public final class MergeSort {
    private static final int CUTOFF = 32;

    private MergeSort() {}

    public static void sort(int[] a, Metrics m) {
        if (a == null || a.length < 2) return;
        if (m == null) m = new Metrics();
        m.startTimer();
        m.incAllocations(); // buffer
        int[] buf = new int[a.length];
        mergesort(a, buf, 0, a.length - 1, m);
        m.stopTimer();
    }

    private static void mergesort(int[] a, int[] buf, int lo, int hi, Metrics m) {
        m.enter();
        try {
            if (hi - lo + 1 <= CUTOFF) {
                ArraysUtil.insertionSort(a, lo, hi, m);
                return;
            }
            int mid = lo + (hi - lo) / 2;
            mergesort(a, buf, lo, mid, m);
            mergesort(a, buf, mid + 1, hi, m);

            int i = lo, j = mid + 1, k = lo;
            while (i <= mid && j <= hi) {
                if (m != null) m.incComparisons();
                if (a[i] <= a[j]) buf[k++] = a[i++];
                else buf[k++] = a[j++];
            }
            while (i <= mid) buf[k++] = a[i++];
            while (j <= hi) buf[k++] = a[j++];
            System.arraycopy(buf, lo, a, lo, hi - lo + 1);
        } finally {
            m.exit();
        }
    }
}
