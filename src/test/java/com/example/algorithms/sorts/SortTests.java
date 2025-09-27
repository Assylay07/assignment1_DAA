package com.example.algorithms.sorts;

import com.example.algorithms.MergeSort;
import com.example.algorithms.QuickSort;
import com.example.algorithms.util.Metrics;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

public class SortTests {

    @Test
    public void testMergeSortRandom() {
        int n = 2000;
        int[] a = randArray(n);
        int[] expected = a.clone();
        Arrays.sort(expected);
        Metrics m = new Metrics();
        MergeSort.sort(a, m);
        assertArrayEquals(expected, a);
        System.out.println("MergeSort metrics: " + m);
    }

    @Test
    public void testQuickSortRandomAndDepth() {
        int n = 2000;
        int[] a = randArray(n);
        int[] expected = a.clone();
        Arrays.sort(expected);
        Metrics m = new Metrics();
        QuickSort.sort(a, m);
        assertArrayEquals(expected, a);
        // Depth should be bounded typically ~ O(log n); we check it's not insane
        assertTrue(m.getMaxDepth() < 1000);
        System.out.println("QuickSort metrics: " + m);
    }

    private int[] randArray(int n) {
        Random rnd = new Random(123);
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = rnd.nextInt(1000);
        return a;
    }
}
