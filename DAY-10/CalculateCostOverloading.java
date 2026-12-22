import java.util.Scanner;

public class CalculateCostOverloading {
    private static double getMaterialRate(int material) {
        if (material == 1) {
            return 5;
        }
        if (material == 2) {
            return 8;
        }
        return 12;
    }

    private double calculateCost(int side, int material) {
        return side * side * getMaterialRate(material);
    }

    private double calculateCost(int length, int breadth, int material) {
        return length * breadth * getMaterialRate(material);
    }

    private double calculateCost(double radius, int material) {
        return Math.PI * radius * radius * getMaterialRate(material);
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int count = sc.nextInt();
            double squareCost = 0;
            double rectangleCost = 0;
            double circleCost = 0;
            double total = 0;
            CalculateCostOverloading calculator = new CalculateCostOverloading();

            for (int i = 0; i < count; i++) {
                int choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        squareCost = calculator.calculateCost(sc.nextInt(), sc.nextInt());
                        total += squareCost;
                        break;
                    case 2:
                        rectangleCost = calculator.calculateCost(
                                sc.nextInt(), sc.nextInt(), sc.nextInt());
                        total += rectangleCost;
                        break;
                    case 3:
                        circleCost = calculator.calculateCost(
                                sc.nextDouble(), sc.nextInt());
                        total += circleCost;
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown shape choice: " + choice);
                }
            }

            if (squareCost != 0) {
                System.out.println(squareCost);
            }
            if (rectangleCost != 0) {
                System.out.println(rectangleCost);
            }
            if (circleCost != 0) {
                System.out.printf("%.2f%n", circleCost);
            }
            System.out.printf("%.2f%n", total);
        }
    }
}
