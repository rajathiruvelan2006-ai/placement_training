import java.util.Scanner;

public class PrimesInRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int start = sc.nextInt();
        int end = sc.nextInt();
        boolean first = true;

        for (int number = Math.max(start, 2); number <= end; number++) {
            boolean isPrime = true;
            for (int divisor = 2; divisor <= number / divisor; divisor++) {
                if (number % divisor == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                if (!first) {
                    System.out.print(",");
                }
                System.out.print(number);
                first = false;
            }
        }
        System.out.println();
    }
}
