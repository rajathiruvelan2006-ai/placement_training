# Day 15

## Binary search

Binary search works on an array sorted in ascending order. Each comparison
eliminates half of the remaining search range, so searching takes `O(log N)`
time. `BinarySearch` prints the matching index or `element is not found`.
`RecursiveBinarySearch` demonstrates the recursive form and prints `-1` when
the key is absent.

## Search insert position

`SearchInsertPosition` uses a lower-bound binary search to find the first index
whose value is greater than or equal to the key. It prints the existing index
if found, or the position where the key would belong. The array is not changed.
Time complexity is `O(log N)` and auxiliary space is `O(1)`.

## First and last occurrence

`FirstLastOccurrence` uses lower and upper bounds to print the first index,
last index, and number of occurrences of a key in a sorted array. If the key is
absent, it prints `-1 -1 0`. Its time complexity is `O(log N)` and auxiliary
space is `O(1)`.

## Sorting

Bubble sort swaps adjacent out-of-order values, selection sort selects the
smallest remaining value, and insertion sort inserts each next value into the
already-sorted prefix. Each example sorts in ascending order in place. Bubble
and insertion sort are stable; selection sort is not stable. All three have
`O(N^2)` worst-case time complexity and `O(1)` auxiliary space. Bubble sort
stops early when a pass makes no swaps.

## Running an example

Compile and run from the repository root. Replace the filename and class name
with the example you want:

```sh
javac DAY-15/SearchInsertPosition.java
java -cp DAY-15 SearchInsertPosition
```

Inputs are whitespace-separated. Binary-search and sorting examples read `N`,
then `N` integers, then the key where applicable. The sorted-search examples
expect ascending input; `FirstLastOccurrence` permits duplicates. Sort
examples print the sorted values on one line separated by spaces.
