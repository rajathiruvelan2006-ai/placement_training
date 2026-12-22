# Day 8

Standalone Java examples for the container-with-most-water problem, shipping
packages within a given number of days, enhanced for-loops, and basic string
operations.

Compile and run an example from the repository root with:

```sh
javac DAY-8/ContainerWithMostWater.java
java -cp DAY-8 ContainerWithMostWater
```

Replace the source file and class name with the desired example. Inputs are
whitespace-separated unless noted:

- `ContainerWithMostWater`: `n`, then `n` non-negative heights. Uses two
  pointers and prints the maximum area.
- `ShipWithinDays`: package count `n`, allowed days, then `n` non-negative
  package weights. Prints the minimum capacity, using binary search.
- `ForEachLoopExample`: `n`, then `n` integers. Prints each value using an
  enhanced `for` loop.
- `PalindromeString`: one line of text. Prints `palindrome` or `not palindrome`;
  comparison is exact and case-sensitive.
- `CharacterTypeCount`: one line of text. Prints counts in this order:
  uppercase letters, lowercase letters, digits, spaces, and other characters.

## Common `String` methods

Java's `String` class is in `java.lang`. Frequently used methods include:

- `length()` returns the number of characters.
- `toLowerCase()` and `toUpperCase()` return case-converted strings.
- `trim()` removes leading and trailing whitespace.
- `concat(other)` joins strings; `+` is also commonly used.
- `replace(old, replacement)` replaces matching characters or sequences.
- `equals(other)` compares string contents and returns a boolean.
- `charAt(index)` returns the character at an index.
- `indexOf(value)` returns the first matching index, or `-1` if not found.
- `toCharArray()` converts the string to a character array.
