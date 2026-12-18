import java.util.Scanner;

public class Question4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int amount = sc.nextInt();
        int discountRate;

        if (amount < 1000) {
            discountRate = 0;
        } else if (amount < 5000) {
            discountRate = 10;
        } else if (amount < 10000) {
            discountRate = 20;
        } else {
            discountRate = 30;
        }

        int discount = amount * discountRate / 100;
        int finalAmount = amount - discount;
        System.out.println("discount" + discount);
        System.out.println("Final amount" + finalAmount);
    }
}
