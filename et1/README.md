# ET1 — Counting Inversions

## Problem

An **inversion** in an array `a` is a pair of indices `(i, j)` such that:

```text
i < j and a[i] > a[j]
```

The exercise asks how to adapt mergesort so that it counts all inversions while
sorting. The number of inversions measures how far the sequence is from being
sorted: a sorted array has zero inversions, while a strictly decreasing array
of length `n` has `n(n - 1) / 2` inversions.

A quadratic solution could compare every pair. The intended solution preserves
mergesort's `O(n log n)` running time and uses a `long` accumulator for the
count.

## Solution described in the PDF

The handwritten solution in [`et1.pdf`](et1.pdf) modifies the supplied
`merge`/`mergesort` skeleton as follows:

1. Change the recursive sorting routine and `merge` to return a `long` instead
   of `void`.
2. Return zero for a base-case interval containing fewer than two elements.
3. Recursively sort the left and right halves and add both returned counts to a
   local accumulator.
4. During the merge, count the inversions with one endpoint in each half.
5. Return the sum of the left, right, and cross-half counts; the public wrapper
   returns the result of the recursive call.

The key observation concerns the moment when the merge selects an element
`aux[j]` from the **right** half while the left-half index `i` still satisfies
`i < mid`. In that situation, the selected right element is smaller than the
current left element. Because the left half is already sorted, every remaining
element in `aux[i..mid)` is also greater than `aux[j]`.

There are exactly `mid - i` such elements, so the merge adds:

```java
inv += mid - i;
```

No other pairs need to be checked individually.

## Why the count is correct

For a call that sorts `[lo, hi)`, split at `mid`, every inversion belongs to
exactly one of three disjoint groups:

- both indices are in `[lo, mid)`, counted by the left recursive call;
- both indices are in `[mid, hi)`, counted by the right recursive call; or
- the first index is in the left half and the second is in the right half,
  counted during the merge.

For each right-half element selected by the merge, the `mid - i` term counts
all and only the inversions formed with the remaining left-half elements.
Summing these contributions therefore counts every inversion exactly once.
Equal values are not inversions, consistent with the strict `a[i] > a[j]`
condition.

## Complexity

- **Time:** `O(n log n)`. The extra addition is constant-time work during a
  merge iteration, so it does not change mergesort's recurrence.
- **Auxiliary space:** `O(n)` for the merge buffer, plus `O(log n)` recursion
  stack space.
- **Counter:** a `long` accommodates much larger inversion counts than a
  32-bit integer, which is important because the maximum count is quadratic in
  `n`.

This directory contains the written theoretical solution only; there is no
standalone Java implementation to compile or run.
