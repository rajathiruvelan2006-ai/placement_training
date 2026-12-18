import java.util.Scanner;

public class Question3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int d = sc.nextInt();

        if (d == 0) {
            System.out.println("Cannot divide by zero");
        } else if (n % d == 0) {
            int quotient = n / d;
            System.out.println("Divisible");
            System.out.println("Quotient:" + quotient);
            System.out.println(quotient % 2 == 0 ? "even" : "odd");
        } else {
            System.out.println("not divisible");
        }
    }
}
