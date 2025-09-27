package com.example.algorithms.closest;

import com.example.algorithms.util.Metrics;

import java.util.Arrays;
import java.util.Comparator;

public final class ClosestPair {

    public static class Result {
        public final double distance;
        public final Point a, b;
        public Result(double distance, Point a, Point b) {
            this.distance = distance; this.a = a; this.b = b;
        }
        @Override public String toString() {
            return String.format("dist=%.6f %s - %s", distance, a, b);
        }
    }

    public static Result findClosest(Point[] points, Metrics m) {
        if (points == null || points.length < 2) return null;
        if (m == null) m = new Metrics();
        m.startTimer();
        Point[] pts = points.clone();
        Arrays.sort(pts, Comparator.comparingDouble(p -> p.x));
        Point[] aux = new Point[pts.length];
        Result r = rec(pts, aux, 0, pts.length - 1, m);
        m.stopTimer();
        return r;
    }

    private static Result rec(Point[] pts, Point[] aux, int lo, int hi, Metrics m) {
        int n = hi - lo + 1;
        if (n <= 3) {
            // brute force, and sort by y
            double best = Double.POSITIVE_INFINITY;
            Point pa = null, pb = null;
            for (int i = lo; i <= hi; i++) {
                for (int j = i + 1; j <= hi; j++) {
                    double d = dist(pts[i], pts[j]);
                    if (d < best) { best = d; pa = pts[i]; pb = pts[j]; }
                }
            }
            Arrays.sort(pts, lo, hi + 1, Comparator.comparingDouble(p -> p.y));
            return new Result(best, pa, pb);
        }

        int mid = (lo + hi) >>> 1;
        double midx = pts[mid].x;
        Result left = rec(pts, aux, lo, mid, m);
        Result right = rec(pts, aux, mid + 1, hi, m);
        Result best = left.distance <= right.distance ? left : right;

        // merge by y into pts[lo..hi] using aux
        int i = lo, j = mid + 1, k = lo;
        while (i <= mid && j <= hi) {
            if (pts[i].y <= pts[j].y) aux[k++] = pts[i++]; else aux[k++] = pts[j++];
        }
        while (i <= mid) aux[k++] = pts[i++];
        while (j <= hi) aux[k++] = pts[j++];
        for (k = lo; k <= hi; k++) pts[k] = aux[k];

        // collect strip (points within best.distance of midx)
        int cnt = 0;
        for (k = lo; k <= hi; k++) {
            if (Math.abs(pts[k].x - midx) < best.distance) {
                aux[cnt++] = pts[k];
            }
        }
        // check up to 7 neighbors
        for (i = 0; i < cnt; i++) {
            for (j = i + 1; j < cnt && (aux[j].y - aux[i].y) < best.distance; j++) {
                double d = dist(aux[i], aux[j]);
                if (d < best.distance) best = new Result(d, aux[i], aux[j]);
            }
        }
        return best;
    }

    private static double dist(Point a, Point b) {
        double dx = a.x - b.x, dy = a.y - b.y;
        return Math.hypot(dx, dy);
    }
}
