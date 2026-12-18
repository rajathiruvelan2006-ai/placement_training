import java.util.Scanner;

public class CountArrangements {
    private static long countArrangements(int number) {
        if (number == 0 || number == 1) {
            return 1;
        }
        return number * countArrangements(number - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        System.out.println(countArrangements(number));
    }
}
