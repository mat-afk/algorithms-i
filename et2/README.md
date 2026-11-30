# ET2 — Selection in a Data Stream

## Problem

The exercise concerns selecting the **`m` largest elements** from a sequence of
`n` values while processing the sequence consecutively. The challenge is to do
so without storing all `n` values: the proposed algorithm must use `O(n)` time
and only `O(m)` additional space.

The formulation considered in the submitted solution processes distinct values
in consecutive blocks of size `m`, with `n` divisible by `m`. It uses a
linear-time selection algorithm as a subroutine, rather than sorting the entire
input or maintaining a data structure containing all elements.

## Algorithm described in the PDF

The handwritten solution in [`et2.pdf`](et2.pdf) maintains a set `S` containing
the best candidates seen so far:

1. Start with `S` empty.
2. Read the next block `B` containing `m` values.
3. Form `A = S ∪ B`, which contains at most `2m` values.
4. Using linear-time selection, find the `m`-th largest value `a` in `A`.
5. Replace `S` with `{x ∈ A : x ≥ a}`.
6. After all `n / m` blocks have been processed, return `S`.

After each iteration, `S` contains exactly the `m` largest values from the
prefix read so far. Only `S` and the current block need to be retained, so the
algorithm never needs access to the complete sequence at once.

## Correctness argument

The central claim is that discarding a value is safe. If a value is not added
to the new set `S`, at least `m` distinct values in `A` are larger than it. That
value therefore cannot belong to the `m` largest values of either the prefix
read so far or the complete sequence.

Conversely, every value that could still belong to the final top-`m` set is
retained. Applying this argument after each block establishes the invariant
that `S` contains the `m` largest values in the processed prefix. When the last
block has been processed, that prefix is the entire sequence, so the returned
set is the desired answer.

## Complexity

There are `n / m` blocks. Each iteration performs linear-time selection and a
filtering step on at most `2m` elements, taking `O(m)` time. Consequently:

```text
T(n) = (n / m) * O(m) = O(n)
M(n) = O(m)
```

The space bound accounts for the current block and the candidate set, together
containing at most `2m` elements, plus the working storage required by the
selection subroutine.

This directory contains the theoretical algorithm and its analysis in PDF form;
it does not include a runnable implementation.
