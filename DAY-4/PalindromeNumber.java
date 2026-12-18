import java.util.Scanner;

public class PalindromeNumber {
    private static int reverse(int number, int reversed) {
        if (number == 0) {
            return reversed;
        }
        return reverse(number / 10, reversed * 10 + number % 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        int reversed = reverse(number, 0);

        if (number == reversed) {
            System.out.println(number + " is a Palindrome number");
        } else {
            System.out.println(number + " is not a Palindrome number");
        }
    }
}
