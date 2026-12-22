import java.util.Scanner;

public class PalindromeString {
    private static boolean isPalindrome(String value) {
        int left = 0;
        int right = value.length() - 1;

        while (left < right) {
            if (value.charAt(left) != value.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String value = sc.nextLine();
            System.out.println(isPalindrome(value) ? "palindrome" : "not palindrome");
        }
    }
}
