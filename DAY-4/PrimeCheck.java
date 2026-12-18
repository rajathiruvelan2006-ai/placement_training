import java.util.Scanner;

public class PrimeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        boolean isPrime = number >= 2;

        for (int divisor = 2; divisor <= number / divisor && isPrime; divisor++) {
            if (number % divisor == 0) {
                isPrime = false;
            }
        }

        System.out.println(isPrime ? "prime number" : "not prime number");
    }
}
