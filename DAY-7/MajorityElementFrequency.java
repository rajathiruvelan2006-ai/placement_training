import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MajorityElementFrequency {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            if (n < 0) {
                throw new IllegalArgumentException("Array size must not be negative.");
            }

            Map<Integer, Integer> frequencies = new HashMap<>();
            for (int i = 0; i < n; i++) {
                int value = sc.nextInt();
                frequencies.put(value, frequencies.getOrDefault(value, 0) + 1);
            }

            for (Map.Entry<Integer, Integer> entry : frequencies.entrySet()) {
                if (entry.getValue() > n / 2) {
                    System.out.println(entry.getKey());
                    return;
                }
            }
            System.out.println("No Majority");
        }
    }
}
