# EP0 — Greatest Common Divisor

## Problem

EP0 is a warm-up exercise on the Euclidean algorithm. For each pair of
non-negative integers `a` and `b`, the program computes their greatest common
divisor (GCD), denoted `gcd(a, b)`.

The exercise introduces the same `Bezout` result type that is developed further
in EP1, but this assignment only uses its `d` field to store the GCD.

## Input and output

The input contains whitespace-separated pairs of integers that fit in a Java
`long`. Reading continues until end of file. For every pair `a b`, the program
prints one line containing `gcd(a, b)`.

Example:

```text
Input:  48 18
Output: 6
```

The files [`io/input`](io/input) and [`io/sol`](io/sol) contain a broader set of
sample pairs and their expected results, including zero values, Fibonacci
numbers, and large 64-bit inputs.

## Implementation

The solution is in [`src/MDC.java`](src/MDC.java) and provides two versions of
the Euclidean algorithm:

- `mdcIter(long a, long b)` repeatedly replaces `(a, b)` with
  `(b, a % b)` in a loop.
- `mdcRec(long a, long b)` applies the same transformation recursively.

Both methods use the identity

```text
gcd(a, b) = gcd(b, a mod b),
```

with `gcd(a, 0) = a` as the base case. The command-line `main` method currently
calls `mdcRec` for every input pair and prints the resulting `d` value.

[`src/Bezout.java`](src/Bezout.java) defines a small container for `d`, `x`, and
`y`, together with helpers used by the extended algorithm in EP1. Its `verify`
method uses `BigInteger` when checking the identity `a*x + b*y = d`, avoiding
overflow in that verification calculation. EP0 does not calculate or print the
coefficients.

### Complexity

Ignoring the cost of individual arithmetic operations on `long` values, the
Euclidean algorithm performs `O(log(min(a, b)))` division steps for positive
inputs:

| Method | Time | Auxiliary space |
| --- | --- | --- |
| `mdcIter` | `O(log(min(a, b)))` | `O(1)` |
| `mdcRec` | `O(log(min(a, b)))` | `O(log(min(a, b)))` recursion stack |

## Files

- [`src/MDC.java`](src/MDC.java): iterative and recursive GCD algorithms and
  the input/output driver.
- [`src/Bezout.java`](src/Bezout.java): GCD/Bézout result representation and
  verification helpers.
- [`io/input`](io/input): sample input pairs.
- [`io/sol`](io/sol): expected output for the sample input.
- [`entrypoint.sh`](entrypoint.sh): compilation and execution commands.

## Running

From the repository root:

```bash
# Read pairs interactively or through standard-input redirection
bash run.sh ep0

# Run against the supplied input and print the results
bash run.sh ep0 test

# Compare the results with io/sol; no diff output means success
bash run.sh ep0 diff

# Example using a single pair
printf '48 18\n' | bash run.sh ep0
```

The entrypoint compiles the sources into `ep0/bin/` before executing `MDC`.
