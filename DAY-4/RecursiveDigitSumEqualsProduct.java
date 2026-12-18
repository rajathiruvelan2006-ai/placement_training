import java.util.Scanner;

public class RecursiveDigitSumEqualsProduct {
    private static boolean isAccepted(int number, int sum, int product) {
        if (number == 0) {
            return sum == product;
        }
        int digit = number % 10;
        return isAccepted(number / 10, sum + digit, product * digit);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        System.out.println(isAccepted(number, 0, 1) ? "Accepted" : "Rejected");
    }
}
