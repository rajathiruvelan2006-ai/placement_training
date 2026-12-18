import java.util.Scanner;

public class SumContainingDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of terms");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Number of terms must be positive.");
            return;
        }

        int[] values = new int[n];
        for (int i = 0; i < n; i++) {
            values[i] = sc.nextInt();
        }
        for (int value : values) {
            System.out.print(value + " ");
        }

        System.out.println("\nEnter lucky number");
        int luckyDigit = sc.nextInt();
        if (luckyDigit < 0 || luckyDigit > 9) {
            System.out.println("Lucky number must be a digit from 0 to 9.");
            return;
        }

        int sum = 0;
        for (int value : values) {
            long remaining = Math.abs((long) value);
            while (remaining != 0) {
                if (remaining % 10 == luckyDigit) {
                    sum += value;
                    break;
                }
                remaining /= 10;
            }
            if (value == 0 && luckyDigit == 0) {
                sum += value;
            }
        }
        System.out.println(sum);
    }
}
