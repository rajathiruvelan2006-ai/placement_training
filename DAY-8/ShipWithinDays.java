import java.util.Scanner;

public class ShipWithinDays {
    private static int daysNeeded(int[] weights, long capacity) {
        int days = 1;
        long load = 0;

        for (int weight : weights) {
            if (load + weight > capacity) {
                days++;
                load = 0;
            }
            load += weight;
        }

        return days;
    }

    private static long minimumCapacity(int[] weights, int days) {
        long low = 0;
        long high = 0;
        for (int weight : weights) {
            low = Math.max(low, weight);
            high += weight;
        }

        while (low < high) {
            long capacity = low + (high - low) / 2;
            if (daysNeeded(weights, capacity) <= days) {
                high = capacity;
            } else {
                low = capacity + 1;
            }
        }

        return low;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int days = sc.nextInt();
            if (n <= 0) {
                throw new IllegalArgumentException("Number of packages must be positive.");
            }
            if (days <= 0) {
                throw new IllegalArgumentException("Number of days must be positive.");
            }

            int[] weights = new int[n];
            for (int i = 0; i < n; i++) {
                weights[i] = sc.nextInt();
                if (weights[i] < 0) {
                    throw new IllegalArgumentException("Package weights must not be negative.");
                }
            }

            System.out.println(minimumCapacity(weights, days));
        }
    }
}
