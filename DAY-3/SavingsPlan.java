import java.util.Scanner;

public class SavingsPlan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long amount = sc.nextLong();
        long dailyIncrement = sc.nextLong();
        int days = sc.nextInt();

        long totalSavings = 0;
        long lastDaySavings = 0;
        for (int day = 1; day <= days; day++) {
            lastDaySavings = amount + (long) (day - 1) * dailyIncrement;
            totalSavings += lastDaySavings;
        }

        System.out.println("Total Savings: " + totalSavings);
        System.out.println("Last Day Savings: " + lastDaySavings);
    }
}
