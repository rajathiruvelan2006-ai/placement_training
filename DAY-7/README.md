# Day 7

Standalone Java examples for missing-number and majority-element problems,
matrix operations, grid traversal, and multi-source breadth-first search.

Compile and run an example from the repository root with:

```sh
javac DAY-7/MissingNumber.java
java -cp DAY-7 MissingNumber
```

Replace `MissingNumber.java` and `MissingNumber` with the desired source file
and class name. Inputs are whitespace-separated:

- `MissingNumber`: `n`, then `n - 1` distinct values from `1` through `n`.
- `MajorityElement` and `MajorityElementFrequency`: `n`, then `n` integers.
  The first uses Boyer-Moore voting and verifies the candidate; the second
  counts frequencies with a map. Both print `No Majority` if none exists.
- `MatrixTriangleSums`: square dimension `n`, then `n * n` values. The
  diagonal is excluded from the upper and lower sums.
- `MatrixTranspose`: row count, column count, then the matrix values.
- `NumberOfIslands`: row count, column count, then a grid of `0`s and `1`s.
  Only horizontal and vertical neighbors are connected.
- `NumberOfIslandsEightDirections`: same grid input, with diagonal neighbors
  also considered connected. This uses depth-first traversal to mark each
  connected component; it is not a backtracking search.
- `RottingOranges`: row count, column count, then a grid where `0` is empty,
  `1` is fresh, and `2` is rotten. It prints the minutes until all fresh
  oranges rot, or `-1` if that is impossible.
