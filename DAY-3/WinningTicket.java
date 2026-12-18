import java.util.Scanner;

class WinningTicket {
    private static int digitTotal(long number) {
        int total = 0;
        while (number > 0) {
            total += number % 10;
            number /= 10;
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long start = sc.nextLong();
        long end = sc.nextLong();

        long winningTicket = start;
        int highestDigitTotal = -1;
        for (long ticket = start; ticket <= end; ticket++) {
            int total = digitTotal(ticket);
            if (total > highestDigitTotal) {
                highestDigitTotal = total;
                winningTicket = ticket;
            }
        }

        System.out.println("Winning Ticket: " + winningTicket);
        System.out.println("Digit Total: " + highestDigitTotal);
    }
}
