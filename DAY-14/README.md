# Day 14

## Wrapper classes

Wrapper classes represent primitive values as objects and provide conversions between primitive values, strings, and wrapper objects. They are in `java.lang`, which is imported automatically. Examples include `Integer`, `Double`, `Character`, and `Boolean`.

Use the static `valueOf` methods rather than wrapper constructors; constructors such as `new Integer(...)` are deprecated.

### Primitive to wrapper and wrapper to primitive

```java
class Main {
    public static void main(String[] args) {
        int number = 5;
        Integer wrapped = Integer.valueOf(number);
        int primitive = wrapped.intValue();

        System.out.println(wrapped + " " + primitive);
    }
}
```

Output:

```text
5 5
```

Java also supports autoboxing and unboxing, so `Integer wrapped = number;` and `int primitive = wrapped;` are valid equivalents in ordinary code.

### Primitive to string

```java
class Main {
    public static void main(String[] args) {
        int number = 100;
        String text = Integer.toString(number);
        System.out.println(text);
        System.out.println(text.getClass().getSimpleName());
    }
}
```

Output:

```text
100
String
```

### String to wrapper or primitive

```java
class Main {
    public static void main(String[] args) {
        String text = "123";
        Integer wrapped = Integer.valueOf(text);
        int primitive = Integer.parseInt(text);
        System.out.println(wrapped + " " + primitive);
    }
}
```

Output:

```text
123 123
```

`valueOf` returns an `Integer`; `parseInt` returns an `int`. Invalid numeric text causes `NumberFormatException`.

### Sum command-line arguments

Pass numbers after the class name, for example `java Main 10 20 30`:

```java
class Main {
    public static void main(String[] args) {
        int sum = 0;
        for (String arg : args) {
            sum += Integer.parseInt(arg);
        }
        System.out.println(sum);
    }
}
```

Output for `java Main 10 20 30`:

```text
60
```

## Packages

A package groups related classes and interfaces. Java has built-in packages and user-defined packages. `java.lang` is automatically available; other packages can be used with `import` statements.

Some commonly used packages:

- `java.io`: file and stream I/O classes, such as `FileInputStream` and `DataInputStream`.
- `java.util`: utilities and collections, such as `ArrayList`, `Stack`, and `Queue`.
- `java.net`: networking classes, including `Socket` and `ServerSocket`.
- `java.awt`: classes for graphical user interfaces.
- `java.sql`: JDBC classes and interfaces for database access.

### User-defined package example

The package declaration must be the first non-comment line in the source file. Save this as `College/Student.java`:

```java
package College;

public class Student {
    private final int roll;
    private final String name;
    private final double average;

    public Student(int roll, String name, double average) {
        this.roll = roll;
        this.name = name;
        this.average = average;
    }

    public void print() {
        System.out.println("Student Rollno: " + roll);
        System.out.println("Student Name: " + name);
        System.out.println("Student Average: " + average);
    }
}
```

Save this as `Stud.java` in the parent directory:

```java
import College.Student;

class Stud {
    public static void main(String[] args) {
        Student student = new Student(101, "Sabari", 95.5);
        student.print();
    }
}
```

Compile and run from the parent directory with `javac College/Student.java Stud.java` and `java Stud`.

## Access control

Java has four access levels. “Friendly” is an informal name for package-private access; it is written by omitting an access modifier. A protected member is accessible in its package and to subclasses in other packages, subject to Java's subclass-access rules.

| Access level | Same class | Same package | Subclass in another package | Other package, non-subclass |
| --- | --- | --- | --- | --- |
| `public` | Yes | Yes | Yes | Yes |
| `protected` | Yes | Yes | Yes | No |
| package-private (no modifier) | Yes | Yes | No | No |
| `private` | Yes | No | No | No |

## Streams

A stream is a flow of data between a source and a destination. Input streams read data into a program; output streams write data from a program to a destination.

Java I/O streams are commonly grouped by the kind of data they process:

- **Byte streams** handle raw 8-bit bytes. Examples: `BufferedInputStream`, `DataInputStream`, `DataOutputStream`, `FileInputStream`, and `FileOutputStream`.
- **Character streams** handle text characters. Examples: `BufferedReader`, `BufferedWriter`, `FileReader`, and `FileWriter`.

`InputStreamReader` converts bytes from an input stream into characters, and `OutputStreamWriter` converts characters into bytes. These are character-stream bridge classes, so they can be used to connect byte streams to character-based text processing.
