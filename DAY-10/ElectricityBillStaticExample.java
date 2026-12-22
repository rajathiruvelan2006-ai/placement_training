import java.util.Scanner;

public class ElectricityBillStaticExample {
    private final int number;
    private final int units;
    private final String name;

    public ElectricityBillStaticExample(int number, String name, int units) {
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

    private static void displayBill() {
        try (Scanner sc = new Scanner(System.in)) {
            int number = sc.nextInt();
            String name = sc.next();
            int units = sc.nextInt();

            ElectricityBillStaticExample bill =
                    new ElectricityBillStaticExample(number, name, units);
            System.out.println(bill.number + " " + bill.name);
            System.out.printf("%.2f%n", bill.calculateBill());
        }
    }

    public static void main(String[] args) {
        ElectricityBillStaticExample.displayBill();
    }
}
