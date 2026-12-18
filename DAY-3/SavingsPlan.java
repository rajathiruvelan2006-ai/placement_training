import java.util.Scanner;

class SavingsPlan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long amount = sc.nextLong();
        long increment = sc.nextLong();
        long days = sc.nextLong();

        long totalSavings = 0;
        long lastDaySavings = 0;
        for (long day = 0; day < days; day++) {
            totalSavings += amount;
            lastDaySavings = amount;
            amount += increment;
        }

        System.out.println("Total Savings: " + totalSavings);
        System.out.println("Last Day Savings: " + lastDaySavings);
    }
}
