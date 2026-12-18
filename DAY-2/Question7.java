import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Question7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        Set<Long> seen = new HashSet<>();

        while (n != 1 && seen.add(n)) {
            long sum = 0;
            while (n != 0) {
                long digit = n % 10;
                sum += digit * digit;
                n /= 10;
            }
            n = sum;
        }

        System.out.println(n == 1 ? "Stable" : "Unstable");
    }
}
