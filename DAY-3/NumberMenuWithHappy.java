import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

class NumberMenuWithHappy {
    private static long reverse(long number) {
        long reversed = 0;
        while (number > 0) {
            reversed = reversed * 10 + number % 10;
            number /= 10;
        }
        return reversed;
    }

    private static boolean isAdamsNumber(long number) {
        long reversed = reverse(number);
        return number * number == reverse(reversed * reversed);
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

    private static boolean isHappyNumber(long number) {
        Set<Long> seen = new HashSet<>();
        while (number != 1 && seen.add(number)) {
            long total = 0;
            while (number > 0) {
                long digit = number % 10;
                total += digit * digit;
                number /= 10;
            }
            number = total;
        }
        return number == 1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("1.Adam's Number");
            System.out.println("2.Reverse Number");
            System.out.println("3.Prime number");
            System.out.println("4.Happy number");
            System.out.println("5.Exit");
            choice = sc.nextInt();

            switch (choice) {
                case 1: {
                    long number = sc.nextLong();
                    System.out.println(isAdamsNumber(number) ? "Adam number" : "not Adam");
                    break;
                }
                case 2: {
                    long number = sc.nextLong();
                    System.out.println(reverse(number));
                    break;
                }
                case 3: {
                    long number = sc.nextLong();
                    System.out.println(isPrime(number) ? "Prime" : "Not Prime");
                    break;
                }
                case 4: {
                    long number = sc.nextLong();
                    System.out.println(isHappyNumber(number) ? "Happy number" : "Not Happy");
                    break;
                }
                case 5:
                    System.out.println("Thankyou");
                    break;
                default:
                    System.out.println("Invalid Choice");
            }
        } while (choice != 5);
    }
}
