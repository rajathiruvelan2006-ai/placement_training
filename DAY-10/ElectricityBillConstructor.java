import java.util.Scanner;

public class ElectricityBillConstructor {
    private final int number;
    private final int units;
    private final String name;

    public ElectricityBillConstructor(int number, String name, int units) {
        this.number = number;
        this.name = name;
        this.units = units;
    }

    public double calculateBill() {
        if (units > 200) {
            return 550 + (units - 200) * 5;
        }
        if (units >= 101) {
            return 250 + (units - 100) * 3;
        }
        return 50 + units * 2;
    }

    public void displayBill() {
        System.out.println(number + " " + name);
        System.out.printf("%.2f%n", calculateBill());
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int number = sc.nextInt();
            String name = sc.next();
            int units = sc.nextInt();

            ElectricityBillConstructor bill =
                    new ElectricityBillConstructor(number, name, units);
            bill.displayBill();
        }
    }
}
