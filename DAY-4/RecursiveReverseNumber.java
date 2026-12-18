import java.util.Scanner;

public class RecursiveReverseNumber {
    private static int reverse(int number, int reversed) {
        if (number == 0) {
            return reversed;
        }
        return reverse(number / 10, reversed * 10 + number % 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        System.out.println(reverse(number, 0));
    }
}
