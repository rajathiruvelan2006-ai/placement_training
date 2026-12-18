import java.util.Scanner;

public class RecursiveLampCount {
    private static long countLamps(int number) {
        if (number == 1) {
            return 1;
        }
        return number + countLamps(number - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        System.out.println(countLamps(number));
    }
}
