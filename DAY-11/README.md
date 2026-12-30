# Day 11

Standalone Java examples for constructor overloading, inheritance, method
overriding, and multilevel inheritance.

Compile and run an example from the repository root with:

```sh
javac DAY-11/ConstructorOverloading.java
java -cp DAY-11 ConstructorOverloading
```

Replace the source file and class name with the desired example:

- `ConstructorOverloading`: choice `1`, `2`, or `3`, followed by the bank item
  ID and weight; choices `2` and `3` also take an experience flag (`0` or `1`),
  and choice `3` also takes a value. The result is calculated as weight times
  40, plus 100 when experienced, plus 2% of value when supplied.
- `InheritanceOverride`: no input. Uses `super` to initialize a circle radius
  and overrides `print` to display both the circle area and rectangle area.
- `TransportEmployee`: employee ID, full name on its own line, salary, and
  commute distance. Prints the employee, transport allowance, and final salary.
- `CertificationResult`: registration number, full student name on its own
  line, and three marks. Prints the student, total, average, and certificate.

## Constructor overloading

Constructor overloading means declaring multiple constructors in one class
with different parameter lists. Java chooses the matching constructor at
compile time when an object is created.

## Inheritance

Inheritance lets a subclass extend a superclass with `extends`. A Java class
can directly extend only one class. Common forms include:

- **Single:** one subclass extends one superclass.
- **Multilevel:** a class extends a subclass, forming a chain.
- **Hierarchical:** multiple subclasses extend the same superclass.
- **Multiple and hybrid:** Java classes cannot extend multiple classes, but
  similar designs can be built with interfaces.

The `InheritanceOverride` example shows single inheritance. The
`CertificationResult` example shows a multilevel chain:
`Student` → `AcademicRecord` → `Certification`.

The `super` keyword can call a superclass constructor or access an overridden
superclass method. A `super(...)` constructor call must be the first statement
in a subclass constructor.

## Overriding, `final`, and `finally`

Overriding provides a subclass implementation of an inherited instance method
with the same signature; method dispatch happens at runtime. Overloading uses
the same name with different parameter lists and is resolved at compile time.

- A `final` variable cannot be reassigned after initialization.
- A `final` method cannot be overridden.
- A `final` class cannot be extended.
- A `finally` block is part of exception handling and normally runs when
  control leaves its associated `try`/`catch`; it is not the `final` keyword.
- Finalizers are deprecated and unreliable for resource cleanup. Use
  try-with-resources for resources that need deterministic closing.
