import java.util.Scanner;

public class AdamNumber {
    private static int reverse(int number) {
        int reversed = 0;
        while (number != 0) {
            reversed = reversed * 10 + number % 10;
            number /= 10;
        }
        return reversed;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int square = number * number;
        int reversedSquare = reverse(number) * reverse(number);

        if (reverse(reversedSquare) == square) {
            System.out.println("Adam number");
        } else {
            System.out.println("Not Adam number");
        }
    }
}
