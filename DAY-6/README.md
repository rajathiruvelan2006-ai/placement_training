# Day 6

`RainWaterTrapping.java` demonstrates three ways to calculate trapped rain
water from a list of non-negative bar heights:

- Quadratic scan: O(n²) time and O(1) extra space
- Dynamic programming with left/right maximum arrays: O(n) time and O(n) space
- Two pointers: O(n) time and O(1) extra space

Compile and run from the repository root:

```sh
javac DAY-6/RainWaterTrapping.java
java -cp DAY-6 RainWaterTrapping
```

Enter the number of heights followed by the heights. For example, the input
`10 7 0 4 2 5 0 6 4 0 5` produces `25` for all three approaches.
