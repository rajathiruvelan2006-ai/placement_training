import java.math.BigInteger;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class NumberMenuWithHappy {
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
        BigInteger square = value.multiply(value);
        BigInteger reversedSquare = reversed.multiply(reversed);
        BigInteger reversedReversedSquare =
                new BigInteger(new StringBuilder(reversedSquare.toString()).reverse().toString());
        return square.equals(reversedReversedSquare);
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

    private static boolean isHappy(long number) {
        Set<Long> seen = new HashSet<>();
        while (number != 1 && seen.add(number)) {
            long sum = 0;
            while (number > 0) {
                long digit = number % 10;
                sum += digit * digit;
                number /= 10;
            }
            number = sum;
        }
        return number == 1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("1. Adams Number");
            System.out.println("2. Reverse Number");
            System.out.println("3. Prime Number");
            System.out.println("4. Happy Number");
            System.out.println("5. Exit");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= 4) {
                System.out.print("Enter a number: ");
                long number = sc.nextLong();
                switch (choice) {
                    case 1:
                        System.out.println(isAdamsNumber(number) ? "Adams number" : "Not Adam");
                        break;
                    case 2:
                        System.out.println(reverse(number));
                        break;
                    case 3:
                        System.out.println(isPrime(number) ? "Prime" : "Not Prime");
                        break;
                    case 4:
                        System.out.println(isHappy(number) ? "Happy number" : "Not Happy");
                        break;
                    default:
                        break;
                }
            } else if (choice != 5) {
                System.out.println("Invalid Choice");
            }
        } while (choice != 5);

        System.out.println("Thankyou");
    }
}
