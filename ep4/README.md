# EP4 — Counting Orthogonal Segment Intersections

## Problem

Given a collection of horizontal and vertical line segments, count how many
intersections occur between segments of opposite orientations. Intersections at
segment endpoints are included.

The program reads segment descriptions until end of file:

```text
h x1 x2 y
v x y1 y2
```

- `h x1 x2 y` describes the horizontal segment from `(x1, y)` to `(x2, y)`.
- `v x y1 y2` describes the vertical segment from `(x, y1)` to `(x, y2)`.

The endpoints may be supplied in either order. The normal output is:

```text
total: <number of intersections>
```

For example, [`io/test0.in`](io/test0.in) mixes horizontal and vertical segments
whose intersections must be counted even when they occur at an endpoint.

## Sweep-line approach

[`src/Driver.java`](src/Driver.java) converts the segments into a sequence of
events and processes them from left to right:

1. **START**: insert a horizontal segment's `y` coordinate into the active set
   when the sweep reaches its left endpoint.
2. **QUERY**: when the sweep reaches a vertical segment, count active `y`
   coordinates in the closed interval `[y1, y2]`.
3. **END**: remove the horizontal segment's `y` coordinate after its right
   endpoint has been processed.

At the same `x` coordinate, events are ordered as **START < QUERY < END**. This
ensures that a vertical segment intersects horizontal segments that start or
end exactly at that coordinate.

The active set implements the `RangeIntSet` interface:

```java
void insert(int key);
void delete(int key);
int count(int lo, int hi);
```

Two implementations can be selected by the driver:

- [`ArrayRangeIntSet`](src/ArrayRangeIntSet.java), a straightforward baseline
  backed by an `ArrayList`; and
- [`Treap`](src/Treap.java), a randomized binary search tree enabled with the
  `--treap` option.

## Treap implementation

A **treap** combines two orderings in each node:

- keys obey the **binary-search-tree invariant**; and
- priorities obey a **max-heap invariant**.

[`TreapPriority`](src/TreapPriority.java) generates distinct random priorities
using a fixed seed, making executions reproducible.

The main operations work as follows:

- **Insertion** recursively follows the key ordering. After inserting into a
  child, a left or right rotation restores the heap invariant if that child now
  has a larger priority than its parent.
- **Deletion** recursively finds the key and replaces the deleted node with the
  merge of its two subtrees. The merge preserves both invariants by choosing
  the root with larger priority at each step.
- **Range counting** recursively counts keys in `[lo, hi]`. If the current key
  is smaller than `lo`, only the right subtree can contribute; if it is larger
  than `hi`, only the left subtree can contribute. Otherwise, the current node
  is counted and both subtrees are searched.

The driver also includes an optional `StdDraw` viewer that displays the sweep
line, the current event, and active or inactive segments.

## Complexity

Let `a` be the number of active horizontal segments and `k` the number of keys
returned by a range-count operation.

| Implementation | Insert | Delete | Count in range |
| --- | ---: | ---: | ---: |
| Array baseline | `O(1)` amortized | `O(a)` | `O(a)` |
| Treap, expected | `O(log a)` | `O(log a)` | `O(log a + k)` |
| Treap, worst case | `O(a)` | `O(a)` | `O(a)` |

The treap bounds are expected bounds because its shape depends on random
priorities. Both active-set implementations use `O(a)` space. Independently of
the active set, sorting the `E = 2H + V` events costs `O(E log E)` time, where
`H` and `V` are the numbers of horizontal and vertical segments.

## Running

Run these commands from the repository root:

| Command | Purpose |
| --- | --- |
| `bash run.sh ep4 test test0` | Run a sample with the treap |
| `bash run.sh ep4 test-base test0` | Run the same sample with the array baseline |
| `bash run.sh ep4 compare test0` | Compare results and elapsed times |
| `bash run.sh ep4 draw test0` | Visualize the sweep using the treap |
| `bash run.sh ep4 draw-base test0` | Visualize the sweep using the baseline |
| `bash run.sh ep4 compare-gen 1000` | Benchmark both implementations on generated input |

Replace `test0` with another prefix in [`io/`](io/), such as `test1` or `big1`.
The visualization commands wait for a key press before each event.

The generator [`gen_all_active.py`](gen_all_active.py) creates a stress case in
which all horizontal segments remain active during the vertical queries. Its
argument controls the number of segments of each orientation. Python 3 is
required for generation, and `/usr/bin/time` is used by the comparison commands.
