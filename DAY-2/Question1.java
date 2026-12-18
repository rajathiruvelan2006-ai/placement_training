import java.util.Scanner;

public class Question1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n % 3 == 0) {
            System.out.println("Hi");
        }
        if (n % 5 == 0) {
            System.out.println("Hello");
        }
    }
}
