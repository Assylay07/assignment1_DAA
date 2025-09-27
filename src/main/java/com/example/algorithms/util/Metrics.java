package com.example.algorithms.util;

public class Metrics {
    private long comparisons = 0;
    private long allocations = 0;
    private int currentDepth = 0;
    private int maxDepth = 0;
    private long startNs = 0;
    private long elapsedNs = 0;

    public void startTimer() { startNs = System.nanoTime(); }
    public void stopTimer() { elapsedNs = System.nanoTime() - startNs; }
    public long elapsedMillis() { return elapsedNs / 1_000_000; }

    public void enter() {
        currentDepth++;
        if (currentDepth > maxDepth) maxDepth = currentDepth;
    }
    public void exit() {
        currentDepth--;
        if (currentDepth < 0) currentDepth = 0;
    }

    public void incComparisons() { comparisons++; }
    public void addComparisons(long v) { comparisons += v; }
    public void incAllocations() { allocations++; }
    public void addAllocations(long v) { allocations += v; }

    public long getComparisons() { return comparisons; }
    public long getAllocations() { return allocations; }
    public int getMaxDepth() { return maxDepth; }
    public long getElapsedNs() { return elapsedNs; }

    public String toCsvRow(String algorithm, int n) {
        return String.format("%s,%d,%d,%d,%d", algorithm, n, elapsedMillis(), maxDepth, comparisons);
    }

    @Override
    public String toString() {
        return "Metrics{" +
                "elapsedMs=" + elapsedMillis() +
                ", maxDepth=" + maxDepth +
                ", comparisons=" + comparisons +
                ", allocations=" + allocations +
                '}';
    }
}
