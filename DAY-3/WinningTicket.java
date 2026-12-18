import java.util.Scanner;

public class WinningTicket {
    private static int digitTotal(long number) {
        int total = 0;
        while (number > 0) {
            total += (int) (number % 10);
            number /= 10;
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int start = sc.nextInt();
        int end = sc.nextInt();

        long winningTicket = start;
        int maxDigitTotal = -1;
        for (long ticket = start; ticket <= end; ticket++) {
            int total = digitTotal(ticket);
            if (total > maxDigitTotal) {
                maxDigitTotal = total;
                winningTicket = ticket;
            }
        }

        System.out.println("Winning Ticket: " + winningTicket);
        System.out.println("Digit Total: " + maxDigitTotal);
    }
}
