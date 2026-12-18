import java.util.Scanner;

public class MajorityElement {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            if (n < 0) {
                throw new IllegalArgumentException("Array size must not be negative.");
            }

            int[] values = new int[n];
            for (int i = 0; i < n; i++) {
                values[i] = sc.nextInt();
            }

            int candidate = 0;
            int votes = 0;
            for (int value : values) {
                if (votes == 0) {
                    candidate = value;
                }
                votes += value == candidate ? 1 : -1;
            }

            int occurrences = 0;
            for (int value : values) {
                if (value == candidate) {
                    occurrences++;
                }
            }

            if (occurrences > n / 2) {
                System.out.println(candidate);
            } else {
                System.out.println("No Majority");
            }
        }
    }
}
