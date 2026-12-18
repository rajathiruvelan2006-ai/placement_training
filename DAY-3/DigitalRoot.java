import java.util.Scanner;

class DigitalRoot {
    private static long digitTotal(long number) {
        long total = 0;
        while (number > 0) {
            total += number % 10;
            number /= 10;
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long number = sc.nextLong();
        int transformations = 0;

        while (number > 9) {
            number = digitTotal(number);
            transformations++;
        }

        System.out.println("Final Value: " + number);
        System.out.println("Transformations: " + transformations);
    }
}
