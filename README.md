# Algorithms and Data Structures I

Coursework for **MAC0121 — Algorithms and Data Structures I**, taught by the
Institute of Mathematics, Statistics and Computer Science (IME) at the
University of São Paulo (USP). This repository follows the course offering from
the **second semester of 2026**.

The goal of the repository is to keep the programming assignments
(*Exercícios-Programa*, or **EPs**) and theoretical exercises
(*Exercícios Teóricos*, or **ETs**) together with their implementations, sample
inputs, and supporting tools. The assignments emphasize both working code and
the reasoning behind algorithmic correctness and efficiency.

## About the course

MAC0121 is an introductory algorithms and data structures course. Its official
objective is to introduce basic programming techniques, fundamental data
structures, and notions of algorithm design and analysis through examples. The
course has **4 class credits** and a total workload of **60 hours**.

The official syllabus includes:

- informal arguments for algorithm correctness and performance analysis;
- abstract data types, arrays, matrices, strings, and dynamic memory allocation;
- pointers, linked lists, and nonlinear linked structures;
- binary trees, stacks, queues, and priority queues implemented with heaps;
- recursion and its applications;
- elementary sorting, quicksort, mergesort, heapsort, radix sort, and indirect
  sorting;
- elementary text processing;
- symbol tables based on arrays, linked lists, binary search, and binary search
  trees; and
- algorithmic strategies such as divide and conquer, greedy algorithms,
  dynamic programming, backtracking, and breadth-first search.

Assessment combines examinations and exercises. Further information is
available on the [2026/2 course page](https://ime.usp.br/~yoshi/2026ii/mac0121/html/)
and in the [official USP syllabus](https://uspdigital.usp.br/jupiterweb/obterDisciplina?nomdis=&sgldis=MAC0121).

## Repository guide

| Directory | Assignment | Main topics |
| --- | --- | --- |
| [`ep0/`](ep0/) | Greatest common divisor | Euclidean algorithm, iteration, and recursion |
| [`ep1/`](ep1/) | Extended greatest common divisor | Bézout coefficients, classical and binary extended Euclidean algorithms |
| [`ep2/`](ep2/) | Pentomino tiling | Backtracking, geometric transformations, and board search |
| [`ep3/`](ep3/) | Point location in a convex polygon | Polar ordering, orientation predicates, and binary search |
| [`ep4/`](ep4/) | Orthogonal segment intersections | Sweep line, range counting, and randomized treaps |
| [`et1/`](et1/) | Counting inversions | Mergesort and divide-and-conquer correctness |
| [`et2/`](et2/) | Selection in a data stream | Linear-time selection and space-bounded algorithms |

Each EP README describes the problem, input and output, implementation,
complexity, and available commands. The ET directories contain handwritten PDF
solutions; their READMEs summarize the problem and the argument presented in
the corresponding document.

## Repository structure

The programming assignments share a common layout:

```text
.
├── run.sh                 # Common launcher
├── epN/
│   ├── entrypoint.sh      # Compilation and assignment-specific commands
│   ├── src/               # Java source code and supplied helper classes
│   ├── io/                # Sample inputs and, where applicable, outputs
│   └── bin/               # Compiled classes (generated locally)
└── etN/
    └── etN.pdf            # Handwritten theoretical solution
```

## Requirements

To build and run the EPs, you need:

- **Bash** and standard Unix command-line tools;
- a **Java Development Kit (JDK)**;
- Princeton's **introcs** standard libraries (`StdIn`, `StdOut`, and `StdDraw`)
  and the `javac-introcs` and `java-introcs` wrappers available on `PATH`;
- **Python 3** for EP4's input generator and `/usr/bin/time` for its benchmark
  commands; and
- a graphical environment for the EP2, EP3, and EP4 visualization commands.

The introcs installation instructions are available on the
[Princeton Java programming page](https://introcs.cs.princeton.edu/java/linux/).

## Running the assignments

Run the common launcher from the repository root:

```bash
bash run.sh <directory> [command] [arguments]
```

The launcher finds the requested EP directory and delegates to its
`entrypoint.sh`, which compiles the Java sources before running the selected
command. For example:

```bash
# Check EP0 against its supplied expected output
bash run.sh ep0 diff

# Run EP2's 6-by-10 sample board
bash run.sh ep2 test 00

# Generate EP3's output for sample 03a
bash run.sh ep3 test 03a

# Compare EP4's array-based and treap-based implementations
bash run.sh ep4 compare test0
```

Without a command, EP0 and EP1 read pairs of integers from standard input. EP2
also reads a board description from standard input. EP3 and EP4 provide
assignment-specific commands documented in their own READMEs. ET1 and ET2 are
written exercises and have no executable programs.

## Notes

These files are individual coursework rather than an official course answer
key. Anyone consulting them for a current or future offering should follow the
course's academic integrity and collaboration policies.
