import java.util.Scanner;

public class ForEachLoopExample {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            if (n < 0) {
                throw new IllegalArgumentException("Number of elements must not be negative.");
            }

            int[] values = new int[n];
            for (int i = 0; i < n; i++) {
                values[i] = sc.nextInt();
            }

            boolean first = true;
            for (int value : values) {
                if (!first) {
                    System.out.print(" ");
                }
                System.out.print(value);
                first = false;
            }
            System.out.println();
        }
    }
}
