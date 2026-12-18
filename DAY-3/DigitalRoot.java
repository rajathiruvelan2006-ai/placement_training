import java.util.Scanner;

public class DigitalRoot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long number = sc.nextLong();
        int transformations = 0;

        while (number > 9) {
            long digitTotal = 0;
            while (number > 0) {
                digitTotal += number % 10;
                number /= 10;
            }
            number = digitTotal;
            transformations++;
        }

        System.out.println("Final Value: " + number);
        System.out.println("Transformations: " + transformations);
    }
}
