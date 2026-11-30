# EP3 — Point Location in a Convex Polygon

## Problem

Given the vertices of a convex polygon in arbitrary order and a collection of
query points, determine whether each query point lies inside the polygon. The
solution must also place the vertices in counterclockwise boundary order.

A naive implementation can test a query against every polygon edge. This EP
instead uses the convexity of the polygon to answer each query with binary
search after a common preprocessing step.

## Input and output

The input has the following form:

```text
n
x1 y1
...
xn yn
q
qx_1 qy_1
...
qx_q qy_q
```

Here, `n` is the number of vertices and `q` is the number of queries. The first
`n` pairs describe the polygon; the final `q` pairs are the query points.

`PolygonDriver` prints:

1. `n`, followed by the `n` vertices in the order constructed by `Polygon`;
2. `q`; and
3. one line per query in the form `x y type`, where `type` is `1` when
   `Polygon.contains` accepts the point and `2` otherwise.

The supplied `.in` and `.out` files demonstrate this format.

## Implementation

### Orientation primitive

[`src/Point.java`](src/Point.java) stores immutable integer coordinates and
implements the two-dimensional cross product

```text
this.cross(a, b) = (a - this) x (b - this).
```

Its sign determines whether the ordered triple turns counterclockwise or
clockwise. Coordinate differences and products are evaluated with `long`
values, avoiding 32-bit overflow in the orientation calculation.

### Polygon preprocessing

[`src/Polygon.java`](src/Polygon.java) builds a counterclockwise representation
as follows:

1. `choosePivot` selects the lowest vertex, breaking ties by choosing the
   leftmost one.
2. `CounterclockwiseComparator` sorts every other vertex around this pivot using
   the cross-product sign.
3. The constructor stores the pivot first, followed by the sorted vertices.

For a convex polygon, this ordering supports a triangle fan
`(v0, vi, vi+1)`, all sharing the pivot `v0`.

### Logarithmic query

`contains(Point p)` first checks that `p` lies in the angular sector between the
first and last fan edges. It then binary-searches the ordered vertices to find
the single fan triangle whose angular sector contains `p`. A final orientation
test against that triangle's non-pivot edge decides the predicate.

The binary search works because the fan triangles are ordered by angle around
the pivot. Unlike a scan over all edges, only `O(log n)` vertices are examined
per query after preprocessing.

### Complexity

For a polygon with `n` vertices and `q` queries:

| Stage | Time | Auxiliary space |
| --- | --- | --- |
| Construct and order the polygon | `O(n log n)` | `O(n)` |
| Answer one query | `O(log n)` | `O(1)` |
| Answer all queries | `O(n log n + q log n)` | `O(n)` for the polygon |

The sorting step dominates preprocessing; the binary searches do not require a
separate triangulation to be stored.

## Supporting files

- [`src/Point.java`](src/Point.java): point representation and orientation
  primitive.
- [`src/Polygon.java`](src/Polygon.java): vertex ordering and point-location
  algorithm.
- [`src/PolygonDriver.java`](src/PolygonDriver.java): text input/output driver.
- [`src/PolygonVisualizer.java`](src/PolygonVisualizer.java): `StdDraw` viewer
  that draws the polygon and colors query points according to their output
  type.
- [`io/`](io/): sample inputs and generated outputs.
- [`entrypoint.sh`](entrypoint.sh): compilation, output generation, and plotting
  commands.

## Running

From the repository root:

```bash
# Generate the .out file associated with a supplied test
bash run.sh ep3 test 03a

# Generate the output and open the graphical visualization
bash run.sh ep3 plot 03a
```

The test argument is a filename prefix: `03a`, for example, selects
`io/test03a.in` and `io/test03a.out`. The `test` command writes the driver's
output to that `.out` file; it does not perform a diff. The `plot` command
additionally feeds the result to `PolygonVisualizer` and requires a graphical
display.
