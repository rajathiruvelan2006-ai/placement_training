# Day 9

Standalone Java examples for encoded-string expansion, pangram detection, anagram checking, and constructing the lexicographically smallest palindrome from a string's characters.

Compile and run an example from the repository root with:

```sh
javac DAY-9/ExpandEncodedString.java
java -cp DAY-9 ExpandEncodedString
```

Replace the source file and class name with the desired example. Inputs are read from standard input:

- `ExpandEncodedString`: one token consisting of text chunks followed by repetition counts. For example, `abc3efg2` prints `abcabcabcefgefg`.
- `Pangram`: one line of text. Prints `Pangram` if it contains every English letter, ignoring case and non-letter characters; otherwise prints `Not Pangram`.
- `Anagram`: two lines of text. Prints `Anagram` when the lines contain the same English letters with the same frequencies, ignoring case and non-letter characters; otherwise prints `Not Anagram`.
- `LexicographicallySmallestPalindrome`: one lowercase English-letter string. Rearranges its characters into the lexicographically smallest palindrome, or prints `Not Possible` if no palindrome can be formed.

## String and StringBuilder

A Java `String` is immutable: operations that appear to modify it return a new string. `StringBuilder` is mutable and is useful when building or changing text repeatedly.

Common `StringBuilder` methods:

- `append(value)` adds text to the end.
- `insert(index, value)` inserts text at an index.
- `replace(start, end, value)` replaces characters in the half-open range `[start, end)`.
- `delete(start, end)` removes characters in `[start, end)`.
- `deleteCharAt(index)` removes one character.
- `setCharAt(index, value)` replaces one character.
- `reverse()` reverses the builder's contents.

## Anagrams and palindromes

Two strings are anagrams when one can be rearranged to form the other, so each character must occur the same number of times. A palindrome reads the same forward and backward. A pangram contains every letter from `a` to `z` at least once.
