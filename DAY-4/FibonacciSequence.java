import java.util.Scanner;

public class FibonacciSequence {
    private static int fibonacci(int index) {
        if (index == 0) {
            return 0;
        }
        if (index == 1) {
            return 1;
        }
        return fibonacci(index - 1) + fibonacci(index - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = sc.nextInt();

        for (int index = 0; index < count; index++) {
            System.out.println(fibonacci(index));
        }
    }
}
