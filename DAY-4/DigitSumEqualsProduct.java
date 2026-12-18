import java.util.Scanner;

public class DigitSumEqualsProduct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int remaining = number;
        int sum = 0;
        int product = 1;

        while (remaining > 0) {
            int digit = remaining % 10;
            sum += digit;
            product *= digit;
            remaining /= 10;
        }

        System.out.println(sum == product ? "Accepted" : "Rejected");
    }
}
