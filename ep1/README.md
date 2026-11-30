# EP1 — Extended Greatest Common Divisor

## Problem

EP1 extends EP0 by computing not only `d = gcd(a, b)`, but also **Bézout
coefficients** `x` and `y` satisfying

```text
a*x + b*y = d.
```

The exercise explores two families of the extended Euclidean algorithm:

1. the classical division-based algorithm; and
2. the binary algorithm, which uses parity, subtraction, and shifts.

For each input pair, the command-line program prints the GCD. The coefficients
remain available in the returned `Bezout` object for verification and further
use.

## Input and output

The input consists of whitespace-separated pairs of non-negative integers that
fit in a Java `long`, read until end of file. As usual for this exercise, the
pair `(0, 0)` is excluded. For each pair `a b`, the output is one line containing
`gcd(a, b)`.

For example, for `48 18`, the GCD is `6`, and one valid Bézout identity is

```text
48*(-1) + 18*3 = 6.
```

The program's corresponding output line is simply:

```text
6
```

The supplied [`io/input`](io/input) and [`io/sol`](io/sol) files contain sample
pairs and their expected GCDs.

## Implementation

### Result representation

[`src/Bezout.java`](src/Bezout.java) stores a triple `(d, x, y)` and provides
helpers used by the algorithms:

- `flip()` swaps `x` and `y`, which corresponds to swapping `a` and `b`;
- `liftB2(a, b)` lifts a Bézout identity for `(a, b)` to one for `(a, 2*b)`;
- `verify(a, b)` checks positivity and divisibility conditions and verifies
  `a*x + b*y = d` using `BigInteger` arithmetic to avoid overflow in the check.

### Classical extended Euclidean algorithm

[`src/MDC.java`](src/MDC.java) contains two classical implementations:

- `mdcClsIter` maintains the current and previous remainders together with
  their coefficient pairs. Each quotient updates all three sequences.
- `mdcClsRec` recursively solves `(b, a % b)` and then transforms the returned
  coefficients. If `a' = b`, `b' = a % b`, and
  `a'*x' + b'*y' = d`, the coefficients for `(a, b)` are
  `x = y'` and `y = x' - floor(a/b)*y'`.

Both return `new Bezout(d, x, y)`.

### Binary extended Euclidean algorithm

The binary implementations avoid the division-based Euclidean recurrence:

- `mdcBinIter` removes common factors of two, then updates remainders and their
  Bézout coefficients using subtraction, parity tests, swaps, and right shifts.
  When halving a remainder, it also adjusts the coefficients so that the
  associated identity remains valid. The `swapped` flag restores the original
  argument order before returning.
- `mdcBinRec` handles the same cases recursively: two even arguments, an odd
  first argument with an even second argument, two ordered odd arguments, and
  the fallback argument swap. It uses `liftB2` and `flip` to reconstruct the
  appropriate coefficients.

The `main` method currently selects **`mdcBinRec`**. The other three public
methods make it possible to compare the classical/binary and
iterative/recursive approaches.

### Complexity

All four versions perform a logarithmic number of Euclidean reduction steps
under the standard analysis, treating arithmetic on `long` values as constant
time. The iterative versions use `O(1)` auxiliary space. The recursive versions
add stack space proportional to their recursion depth, which is logarithmic in
the input magnitude.

## Files

- [`src/MDC.java`](src/MDC.java): four extended GCD implementations and the
  input/output driver.
- [`src/Bezout.java`](src/Bezout.java): Bézout triple and identity helpers.
- [`io/input`](io/input): sample input pairs.
- [`io/sol`](io/sol): expected GCD output.
- [`entrypoint.sh`](entrypoint.sh): compilation and execution commands.

## Running

From the repository root:

```bash
# Read pairs interactively or through standard-input redirection
bash run.sh ep1

# Run against the supplied input and print the GCDs
bash run.sh ep1 test

# Compare the results with io/sol; no diff output means success
bash run.sh ep1 diff

# Example using a single pair
printf '48 18\n' | bash run.sh ep1
```

The entrypoint compiles both Java files into `ep1/bin/` before running `MDC`.
