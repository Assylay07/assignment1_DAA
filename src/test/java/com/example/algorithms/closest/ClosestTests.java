package com.example.algorithms.closest;

import com.example.algorithms.util.Metrics;
import org.junit.jupiter.api.Test;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

public class ClosestTests {

    @Test
    public void testClosestSmallCompareBruteForce() {
        Random rnd = new Random(1);
        int n = 2000; // for correctness compare to O(n^2) on smaller subsets
        Point[] pts = new Point[n];
        for (int i = 0; i < n; i++) pts[i] = new Point(rnd.nextDouble()*1000, rnd.nextDouble()*1000);
        Metrics m = new Metrics();
        var res = ClosestPair.findClosest(pts, m);
        // brute force check
        double best = Double.POSITIVE_INFINITY;
        for (int i = 0; i < n; i++) for (int j = i+1; j < n; j++) {
            double d = Math.hypot(pts[i].x - pts[j].x, pts[i].y - pts[j].y);
            if (d < best) best = d;
        }
        assertEquals(best, res.distance, 1e-9);
    }
}
