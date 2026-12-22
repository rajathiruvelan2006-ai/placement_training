# Day 10

Standalone Java examples for electricity bills, constructors, static methods,
and method overloading.

Compile and run an example from the repository root with:

```sh
javac DAY-10/ElectricityBillSetter.java
java -cp DAY-10 ElectricityBillSetter
```

Replace the source file and class name with the desired example. Inputs are
whitespace-separated:

- `ElectricityBillSetter`: customer number, one-word customer name, and units
  consumed. Sets the customer's details after creating the object.
- `ElectricityBillConstructor`: the same input; passes customer details to a
  parameterized constructor.
- `ElectricityBillStaticExample`: the same input; calls a static helper that
  creates a bill object and invokes its instance methods.
- `CalculateCostOverloading`: number of shapes, followed by each shape choice
  and its dimensions/material. Choice `1` is a square (`side material`),
  choice `2` is a rectangle (`length breadth material`), and choice `3` is a
  circle (`radius material`). Material `1` costs 5 per square unit, material
  `2` costs 8, and other values cost 12. Prints the last cost entered for each
  shape type and the total of all costs.

## Constructors

A constructor has the same name as its class and no return type. It runs when
an object is created. If a class declares no constructor, Java supplies an
implicit no-argument default constructor. Once any constructor is declared,
Java does not supply that default constructor automatically.

## Static methods

A static method belongs to the class, so it can be called using the class name
without creating an instance of that class. It can directly access static
members only; it cannot use `this` or `super`. To use instance members, a
static method needs an object.

## Polymorphism and overloading

Polymorphism means one interface or method name can have multiple forms.
Compile-time polymorphism includes overloading: methods or constructors share
a name but have different parameter lists. The `CalculateCostOverloading`
example overloads `calculateCost` for squares, rectangles, and circles.
