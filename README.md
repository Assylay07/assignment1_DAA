# Divide-and-Conquer Algorithms Assignment

## Overview
Implemented and analysed four divide-and-conquer algorithms:
- MergeSort (Θ(n log n))
- QuickSort (expected Θ(n log n))
- Deterministic Select (Median-of-Medians, Θ(n))
- Closest Pair of Points in 2D (Θ(n log n))

Metrics collected: running time, recursion depth, comparisons, allocations.

---

## Architecture Notes
- Metrics tracked globally (time, depth, comparisons, allocations).
- QuickSort recurses only on smaller partition → O(log n) depth.
- MergeSort uses cutoff for small n.
- Select recurses only into side with k.
- Closest Pair depth is logarithmic.

---

## Recurrence Analysis
- MergeSort: T(n)=2T(n/2)+Θ(n) ⇒ Θ(n log n).
- QuickSort: T(n)=T(αn)+T((1–α)n)+Θ(n) ⇒ expected Θ(n log n).
- Select: T(n) ≤ T(n/5)+T(7n/10)+Θ(n) ⇒ Θ(n).
- Closest Pair: T(n)=2T(n/2)+Θ(n) ⇒ Θ(n log n).

---

## Experimental Results

### Time vs n
![Time vs n](docs/timeMs_vs_n.png)

### Recursion depth vs n
![Recursion depth vs n](docs/maxDepth_vs_n.png)

### Comparisons vs n
![Comparisons vs n](docs/comparisons_vs_n.png)

---

## Observations
- MergeSort: depth ≈ 11 at n=32000, ~587k comparisons.
- QuickSort: depth ≈ 9 at n=32000, ~593k comparisons; faster due to cache.
- Select: linear scaling (~156k comparisons at n=32000), slower due to constants.
- Closest Pair: ~40 ms at n=32000, Θ(n log n) confirmed.

---

## Summary
Theory matches practice: MergeSort, QuickSort, Closest Pair show Θ(n log n); Select is Θ(n).  
Constant factors affect speed (QuickSort faster than MergeSort, Select slower than both).  
Recursion depth controlled as expected.

---

## Git Workflow
Branches: `main`, `feature/mergesort`, `feature/quicksort`, `feature/select`, `feature/closest`, `feature/metrics`.  
Main commits:
- init project + metrics
- feat mergesort, quicksort, select, closest
- add cli + csv metrics
- add plots + report
- release v1.0

---

## Testing
- Sorting: random + adversarial arrays, depth ≲ 2·log₂n.
- Select: verified vs `Arrays.sort()[k]`.
- Closest Pair: checked against O(n²) for n ≤ 2000.  
