import java.util.Scanner;

public class ConstructorOverloading {
    private final int id;
    private final double weight;
    private final int experience;
    private final double value;

    public ConstructorOverloading(int id, double weight) {
        this(id, weight, 0, 0);
    }

    public ConstructorOverloading(int id, double weight, int experience) {
        this(id, weight, experience, 0);
    }

    public ConstructorOverloading(int id, double weight, int experience, double value) {
        this.id = id;
        this.weight = weight;
        this.experience = experience;
        this.value = value;
    }

    public double calculate() {
        double result = weight * 40;
        if (experience == 1) {
            result += 100;
        }
        if (value != 0) {
            result += value * 0.02;
        }
        return result;
    }

    public void print() {
        System.out.println(id + " " + String.format("%.2f", calculate()));
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int choice = sc.nextInt();
            ConstructorOverloading bank;

            switch (choice) {
                case 1:
                    bank = new ConstructorOverloading(sc.nextInt(), sc.nextDouble());
                    break;
                case 2:
                    bank = new ConstructorOverloading(
                            sc.nextInt(), sc.nextDouble(), sc.nextInt());
                    break;
                case 3:
                    bank = new ConstructorOverloading(
                            sc.nextInt(), sc.nextDouble(), sc.nextInt(), sc.nextDouble());
                    break;
                default:
                    throw new IllegalArgumentException("Unknown choice: " + choice);
            }

            bank.print();
        }
    }
}
