import java.util.Scanner;

public class NumericalIdentityCard {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long number = sc.nextLong();
        long remaining = number;
        long digitTotal = 0;

        while (remaining > 0) {
            digitTotal += remaining % 10;
            remaining /= 10;
        }

        System.out.println("Digit Total: " + digitTotal);
        if (number % digitTotal == 0) {
            System.out.println("Accepted");
        } else {
            System.out.println("Not accepted");
        }
    }
}
