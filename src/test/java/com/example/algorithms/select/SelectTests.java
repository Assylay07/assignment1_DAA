package com.example.algorithms.select;

import org.junit.jupiter.api.Test;
import com.example.algorithms.util.Metrics;
import java.util.Arrays;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

public class SelectTests {

    @Test
    public void testSelectRandom() {
        Random rnd = new Random(42);
        for (int t = 0; t < 100; t++) {
            int n = 200 + rnd.nextInt(300);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(10000);
            int k = rnd.nextInt(n);
            int[] copy = a.clone();
            Arrays.sort(copy);
            Metrics m = new Metrics();
            int kth = DeterministicSelect.selectKth(a, k, m);
            assertEquals(copy[k], kth);
        }
    }
}
