import java.util.Scanner;

public class LexicographicallySmallestPalindrome {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String input = sc.nextLine();
            int[] frequency = new int[26];

            for (int i = 0; i < input.length(); i++) {
                char ch = input.charAt(i);
                if (ch < 'a' || ch > 'z') {
                    System.out.println("Not Possible");
                    return;
                }
                frequency[ch - 'a']++;
            }

            int oddCount = 0;
            int middleIndex = -1;
            for (int i = 0; i < frequency.length; i++) {
                if (frequency[i] % 2 != 0) {
                    oddCount++;
                    middleIndex = i;
                }
            }

            if (oddCount > 1) {
                System.out.println("Not Possible");
                return;
            }

            StringBuilder leftHalf = new StringBuilder();
            for (int i = 0; i < frequency.length; i++) {
                for (int count = 0; count < frequency[i] / 2; count++) {
                    leftHalf.append((char) ('a' + i));
                }
            }

            StringBuilder palindrome = new StringBuilder(leftHalf);
            if (middleIndex != -1) {
                palindrome.append((char) ('a' + middleIndex));
            }
            palindrome.append(new StringBuilder(leftHalf).reverse());
            System.out.println(palindrome);
        }
    }
}
