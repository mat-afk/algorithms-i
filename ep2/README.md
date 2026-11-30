# EP2 — Pentomino Tiling

## Problem

A **pentomino** is a connected shape made of five unit squares joined along
their edges. This exercise uses the twelve free pentominoes, conventionally
named `F`, `I`, `L`, `N`, `P`, `T`, `U`, `V`, `W`, `X`, `Y`, and `Z`.

Given a rectangular board with some blocked cells, the goal is to cover every
unblocked cell with pentominoes without overlaps or out-of-bounds cells. Each
of the twelve piece types may be used **at most once**, and pieces may be rotated
or reflected. Consequently, a 60-cell board uses all twelve pieces, while a
smaller valid board uses a subset of them.

The task is an exact-cover-style search: choose shapes and placements that fill
the board exactly while respecting the uniqueness constraint.

## Input and output

The first input line contains:

```text
rows columns blocked
```

It is followed by `blocked` pairs of zero-based coordinates:

```text
blockedRow blockedColumn
```

For example, `6 10 0` describes an empty 6-by-10 board. The input files also
include 5-by-12, 4-by-15, and 3-by-20 rectangles, plus custom boards with
blocked cells.

The program prints the board as `rows` lines of `columns` characters:

- `B` marks a blocked cell;
- a pentomino name marks a cell occupied by that piece; and
- every unblocked cell in a successful result belongs to exactly one five-cell
  piece.

## Implementation

The complete solver is in [`src/Pentomino.java`](src/Pentomino.java).

### Piece representation and orientations

Each base piece is stored as five `(x, y)` integer coordinates. Before the
search begins, the program builds an orientation table containing:

- the original piece and its rotations by 90, 180, and 270 degrees; and
- its reflection and the four corresponding rotations.

Every orientation is **normalized** by subtracting its minimum `x` and `y`
coordinates, so its coordinates are relative to a convenient top-left bounding
box. The implementation evaluates all eight generated candidates even when a
piece's symmetry makes some of them identical.

### Backtracking search

The recursive `backtrack` method uses a `char[][]` board and a `used` array:

1. Find the first free cell in row-major order.
2. If there is no free cell, the board is solved.
3. Try every unused piece, every orientation, and every cell of that orientation
   as an anchor over the selected free cell.
4. Check that all five cells are in bounds and currently free.
5. Place the piece, mark its type as used, and recurse.
6. If the recursive call fails, remove the piece and restore the flags before
   trying the next candidate.

Choosing the first free cell removes the need to consider placements unrelated
to that cell: every complete solution must cover it, and one of the attempted
anchors will do so. The fixed piece order and orientation order make the search
deterministic.

The `solve` method validates that the board is rectangular. When the board has
more columns than rows, it transposes the board before searching and copies a
successful result back to the original orientation. This preserves the answer
while allowing the row-major search to operate on the preferred shape.

### Complexity

Backtracking has **exponential worst-case running time**: the number of partial
boards can grow rapidly with the number of available cells, and there is no
polynomial guarantee for arbitrary instances. Board storage takes `O(rows *
columns)` space. The piece/orientation tables and the `used` flags have fixed
size, and recursion uses at most one level per placed piece.

## Files

- [`src/Pentomino.java`](src/Pentomino.java): piece definitions, orientation
  generation, validation, backtracking solver, and text driver.
- `src/PentominoChecker.class`: supplied compiled checker.
- `src/Plotter.class`: supplied compiled graphical board viewer.
- [`io/`](io/): numbered sample boards, including rectangles and custom layouts.
- [`entrypoint.sh`](entrypoint.sh): compilation, test, and plotting commands.

## Running

From the repository root:

```bash
# Read a board description from standard input
bash run.sh ep2

# Solve a supplied test by its numeric prefix
bash run.sh ep2 test 00
bash run.sh ep2 test 04

# Solve a test and display the result with the supplied Plotter
bash run.sh ep2 plot 00

# Pipe an empty 6-by-10 board directly to the solver
printf '6 10 0\n' | bash run.sh ep2
```

The `plot` command opens a graphical window and therefore requires a display.
The entrypoint compiles `Pentomino.java` into `ep2/bin/` before execution.
