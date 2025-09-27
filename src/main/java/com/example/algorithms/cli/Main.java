package com.example.algorithms.cli;

import com.example.algorithms.closest.ClosestPair;
import com.example.algorithms.closest.Point;
import com.example.algorithms.select.DeterministicSelect;
import com.example.algorithms.MergeSort;
import com.example.algorithms.QuickSort;
import com.example.algorithms.util.Metrics;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class Main {
    public static void main(String[] args) throws IOException {
        // Simple CLI: run algorithms on random arrays and emit CSV to stdout/file
        int n = 10000;
        if (args.length >= 1) n = Integer.parseInt(args[0]);

        int[] a = generateRandomArray(n, 0.0);

        // MergeSort
        Metrics m1 = new Metrics();
        int[] b = a.clone();
        MergeSort.sort(b, m1);
        System.out.println("MergeSort: " + m1);

        // QuickSort
        Metrics m2 = new Metrics();
        int[] c = a.clone();
        QuickSort.sort(c, m2);
        System.out.println("QuickSort: " + m2);

        // DeterministicSelect
        Metrics m3 = new Metrics();
        int k = n/2;
        int[] d = a.clone();
        int kth = DeterministicSelect.selectKth(d, k, m3);
        System.out.println("Select k=" + k + " -> " + kth + " " + m3);

        // Closest pair on random points
        Metrics m4 = new Metrics();
        Random rnd = new Random(123);
        Point[] pts = new Point[n];
        for (int i = 0; i < n; i++) pts[i] = new Point(rnd.nextDouble()*1000, rnd.nextDouble()*1000);
        var res = ClosestPair.findClosest(pts, m4);
        System.out.println("ClosestPair: " + res + " " + m4);

        // write simple CSV
        try (FileWriter fw = new FileWriter("metrics.csv", true)) {
            fw.write(m1.toCsvRow("MergeSort", n) + "\n");
            fw.write(m2.toCsvRow("QuickSort", n) + "\n");
            fw.write(m3.toCsvRow("Select", n) + "\n");
            fw.write(m4.toCsvRow("ClosestPair", n) + "\n");
        }
    }

    private static int[] generateRandomArray(int n, double duplicateRatio) {
        Random rnd = new Random(42);
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = rnd.nextInt(n * 10);
        return a;
    }
}
