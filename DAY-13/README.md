# Day 13

Notes on the `Deque` interface, sets, maps, and exception handling in Java.

## Deque

`Deque` (pronounced “deck”) is a double-ended queue. Elements can be inserted and removed at both the front and rear. Implementations include `ArrayDeque` and `LinkedList`.

```java
Deque<Integer> numbers = new ArrayDeque<>();
numbers.addFirst(10);
numbers.addLast(20);
System.out.println(numbers.removeFirst()); // 10
System.out.println(numbers.removeLast());  // 20
```

## Set

A `Set` stores unique elements; adding an element that is already present does not add another copy.

- `HashSet` stores unique elements without guaranteeing iteration order.
- `LinkedHashSet` maintains insertion order.
- `TreeSet` keeps elements sorted according to their natural ordering or a supplied comparator.

## Map

A `Map` stores key-value pairs. Keys are unique; a later value stored under an existing key replaces its previous value.

- `HashMap` provides key-value storage without guaranteeing iteration order.
- `LinkedHashMap` maintains a defined iteration order, normally insertion order. It uses a linked structure in addition to hash-based lookup.
- `TreeMap` sorts entries by key.
- `Hashtable` is a legacy synchronized map implementation. For most new code, use `HashMap` or another modern `Map` implementation.

## Exception handling

An exception is an event that disrupts a program's normal execution. It is different from a syntax error (invalid source code) and a logical error (the program runs but produces an incorrect result). Java `Error` types generally represent serious conditions that applications do not normally handle.

### Checked and unchecked exceptions

- **Checked exceptions** must be caught or declared with `throws` at compile time. Examples include `IOException`, `FileNotFoundException`, `SQLException`, `ClassNotFoundException`, and `InterruptedException`.
- **Unchecked exceptions** are subclasses of `RuntimeException`; they do not have to be caught or declared. Examples include `NullPointerException`, `ArithmeticException`, `ArrayIndexOutOfBoundsException`, `IllegalArgumentException`, `NumberFormatException`, and `ClassCastException`.

### `try`, `catch`, and `finally`

- A `try` block contains code that may throw an exception.
- A `catch` block handles a matching exception and is skipped if no matching exception is thrown.
- A `finally` block runs when control leaves the `try`/`catch` structure, whether or not an exception was handled. It is optional; try-with-resources is generally preferred for closing resources.
- A `try` may have multiple `catch` blocks. A `catch` must immediately follow its `try` or another `catch`; more specific exception types must come before broader types.

```java
import java.util.InputMismatchException;
import java.util.Scanner;

class Sample {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            System.out.println(a / b);
        } catch (ArithmeticException e) {
            System.out.println("division by zero not possible");
        } catch (InputMismatchException e) {
            System.out.println("input exception");
        }
    }
}
```

For input `8 0`, the program prints:

```text
division by zero not possible
```

For input `a`, the first `nextInt()` throws `InputMismatchException` and the program prints:

```text
input exception
```

## User-defined exceptions

A custom exception can extend `Exception` (checked) or `RuntimeException` (unchecked). Use the exception message rather than printing from the exception constructor:

```java
import java.util.Scanner;

class InvalidMarkException extends Exception {
    InvalidMarkException(String message) {
        super(message);
    }
}

class Sample {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int mark = sc.nextInt();
            if (mark < 0 || mark > 100) {
                throw new InvalidMarkException("invalid mark");
            }
            System.out.println(mark);
        } catch (InvalidMarkException e) {
            System.out.println(e.getMessage());
        }
    }
}
```

Input `-5` prints `invalid mark`. Since `InvalidMarkException` is checked, it is caught here; alternatively, the calling method could declare it with `throws`.

## Validating production cycles

Each cycle below is checked for temperature, pressure, and voltage. The first failed check rejects that cycle; successful and failed counts are printed after all cycles.

```java
import java.util.Scanner;

class TempValid extends Exception {
    TempValid() { super("Temperature alert"); }
}

class PressValid extends Exception {
    PressValid() { super("Pressure alert"); }
}

class VoltValid extends Exception {
    VoltValid() { super("Voltage alert"); }
}

class Main {
    public static void main(String[] args) {
        int success = 0;
        int failure = 0;

        try (Scanner sc = new Scanner(System.in)) {
            int cycles = sc.nextInt();
            for (int i = 0; i < cycles; i++) {
                int temperature = sc.nextInt();
                int pressure = sc.nextInt();
                int voltage = sc.nextInt();
                System.out.println("Cycle closed");

                try {
                    if (temperature > 100) throw new TempValid();
                    if (pressure > 200) throw new PressValid();
                    if (voltage < 180 || voltage > 250) throw new VoltValid();

                    success++;
                    System.out.println("Production successful");
                } catch (TempValid | PressValid | VoltValid e) {
                    failure++;
                    System.out.println(e.getMessage());
                }
            }
        }

        System.out.println(success + " " + failure + " " + success * 50);
    }
}
```

For this input:

```text
3
80 150 220
90 180 200
100 200 250
```

The output is:

```text
Cycle closed
Production successful
Cycle closed
Production successful
Cycle closed
Production successful
3 0 150
```
