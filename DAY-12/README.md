# Day 12

Notes on reference typecasting, abstract classes, interfaces, and the Java Collections Framework.

## Reference typecasting

A reference variable has a declared (reference) type, while the object has a runtime type. Casting changes how the compiler views a reference; it does not change the object itself.

### Upcasting

Upcasting assigns a subclass object to a superclass reference. It is implicit and safe. The reference can access members available through the superclass type, while overridden instance methods still dispatch to the object's runtime implementation.

```java
class Circle {
    void describe() {
        System.out.println("Circle");
    }
}

class Rectangle extends Circle {
    @Override
    void describe() {
        System.out.println("Rectangle");
    }
}

Circle shape = new Rectangle(); // upcasting
shape.describe();               // Rectangle
```

### Downcasting

Downcasting casts a superclass reference back to a subclass type. It must be explicit and is safe only when the referenced object really is an instance of that subclass. Otherwise, Java throws `ClassCastException` at runtime.

```java
if (shape instanceof Rectangle) {
    Rectangle rectangle = (Rectangle) shape;
    rectangle.describe();
}
```

## Multiple inheritance and interfaces

A Java class can extend only one class. For example, `class C extends A, B` is not valid. Allowing a class to inherit conflicting implementations from multiple classes can make method resolution ambiguous; this is commonly illustrated by the diamond problem.

A class can implement multiple interfaces, which provides multiple inheritance of type:

```java
interface Vehicle {
    void engineType(int choice);
}

interface ElectricVehicle {
    void powerCapacity(int capacity);
}

class Bike implements Vehicle, ElectricVehicle {
    @Override
    public void engineType(int choice) {
        if (choice == 1) System.out.println("Petrol");
        else if (choice == 2) System.out.println("Diesel");
    }

    @Override
    public void powerCapacity(int capacity) {
        System.out.println("Power Capacity is: " + capacity);
    }
}
```

An interface can extend one or more interfaces, for example `interface A extends B`. A class implements interfaces with the `implements` keyword, for example `class D implements A, B, C`.

## Abstraction and abstract classes

Abstraction exposes essential behavior while hiding implementation details. Abstract classes and interfaces are common ways to express abstractions.

An abstract method has no method body and must be implemented by a concrete subclass. An abstract class cannot be instantiated directly. It can contain constructors, fields, abstract methods, and concrete methods.

```java
abstract class Polygon {
    abstract double area();
    abstract double perimeter();
}

class Rectangle extends Polygon {
    private final double side1;
    private final double side2;

    Rectangle(double side1, double side2) {
        this.side1 = side1;
        this.side2 = side2;
    }

    @Override
    double area() {
        return side1 * side2;
    }

    @Override
    double perimeter() {
        return 2 * side1 + 2 * side2;
    }
}

class Main {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(5, 10);
        System.out.println("Area of Rectangle = " + rectangle.area());
        System.out.println("Perimeter of Rectangle = " + rectangle.perimeter());
    }
}
```

Output:

```text
Area of Rectangle = 50.0
Perimeter of Rectangle = 30.0
```

The original example labels `2 * side1 + 2 * side2` as volume; that calculation is the rectangle's perimeter, so the example above names it accordingly.

Interfaces are not limited to abstract methods in modern Java: they may also declare default, static, and private methods. Abstract classes are useful when related classes need shared state or implementation; interfaces are useful for shared contracts and multiple type inheritance.

## Implementing multiple interfaces

A class must implement each abstract method required by the interfaces it implements. For example, a student can satisfy both academic and sports contracts:

```java
interface Academics {
    void academic(int mark);
}

interface Sports {
    void sports(int choice);
}

class Student implements Academics, Sports {
    @Override
    public void academic(int mark) {
        System.out.println("Yes");
    }

    @Override
    public void sports(int choice) {
        if (choice == 1) System.out.println("Sports: Yes");
        else System.out.println("Sports: No Medal");
    }
}
```

## Collections Framework

`Iterable` is the root interface for objects that can be traversed with an enhanced `for` loop. `Collection` extends `Iterable` and is the parent interface for collection types such as `List`, `Set`, and `Queue` (`Map` is part of the framework but does not extend `Collection`).

### List

A `List` is ordered and allows duplicates. Common implementations include `ArrayList`, `LinkedList`, and `Vector`. Common operations include `add`, `remove`, `clear`, `size`, and `sort`.

### Stack

`Stack` is a class (it extends `Vector`, which implements `List`). Its traditional methods include `push`, `pop`, `peek`, and `isEmpty`. For new code, `Deque` implementations such as `ArrayDeque` are generally preferred for stack behavior.

### Queue and PriorityQueue

A queue commonly processes elements in FIFO order. `PriorityQueue` instead retrieves elements according to their natural ordering or a supplied `Comparator`; its head is the least element by default. Its internal heap arrangement is an implementation detail, and iteration is not guaranteed to be sorted.
