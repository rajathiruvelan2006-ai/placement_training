public class InheritanceOverride {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(14, 10, 20);
        rectangle.print();
    }
}

class Circle {
    private final int radius;

    public Circle(int radius) {
        this.radius = radius;
    }

    public void print() {
        System.out.printf("%.2f%n", 3.14 * radius * radius);
    }
}

class Rectangle extends Circle {
    private final int length;
    private final int breadth;

    public Rectangle(int radius, int length, int breadth) {
        super(radius);
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    public void print() {
        super.print();
        System.out.println(length * breadth);
    }
}
