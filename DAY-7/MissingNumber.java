import java.util.Scanner;

public class MissingNumber {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            if (n < 1) {
                throw new IllegalArgumentException("n must be positive.");
            }

            long expectedSum = (long) n * (n + 1) / 2;
            long actualSum = 0;
            for (int i = 0; i < n - 1; i++) {
                actualSum += sc.nextInt();
            }

            System.out.println(expectedSum - actualSum);
        }
    }
}
