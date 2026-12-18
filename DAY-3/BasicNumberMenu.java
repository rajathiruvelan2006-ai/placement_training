import java.math.BigInteger;
import java.util.Scanner;

public class BasicNumberMenu {
    private static long reverse(long number) {
        long reversed = 0;
        while (number > 0) {
            reversed = reversed * 10 + number % 10;
            number /= 10;
        }
        return reversed;
    }

    private static boolean isAdamsNumber(long number) {
        BigInteger value = BigInteger.valueOf(number);
        BigInteger reversed = new BigInteger(new StringBuilder(value.toString()).reverse().toString());
        BigInteger reversedSquare = reversed.multiply(reversed);
        BigInteger reversedReversedSquare =
                new BigInteger(new StringBuilder(reversedSquare.toString()).reverse().toString());
        return value.multiply(value).equals(reversedReversedSquare);
    }

    private static boolean isPrime(long number) {
        if (number < 2) {
            return false;
        }
        for (long divisor = 2; divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Reverse Number");
        System.out.println("2. Adams Number");
        System.out.println("3. Prime Number");
        System.out.println("4. Odd or Even");
        int choice = sc.nextInt();

        if (choice < 1 || choice > 4) {
            System.out.println("Invalid Choice");
            return;
        }

        System.out.print("Enter a number: ");
        long number = sc.nextLong();
        switch (choice) {
            case 1:
                System.out.println("Reversed Number = " + reverse(number));
                break;
            case 2:
                System.out.println(isAdamsNumber(number) ? "Adams Number" : "Not an Adams Number");
                break;
            case 3:
                System.out.println(isPrime(number) ? "Prime Number" : "Not a Prime Number");
                break;
            case 4:
                System.out.println(number % 2 == 0 ? "Even Number" : "Odd Number");
                break;
            default:
                System.out.println("Invalid Choice");
        }
    }
}
