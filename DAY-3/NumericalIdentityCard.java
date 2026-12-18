import java.util.Scanner;

class NumericalIdentityCard {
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
        System.out.println(number % digitTotal == 0 ? "Accepted" : "Not accepted");
    }
}
