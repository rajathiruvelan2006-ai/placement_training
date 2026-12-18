import java.util.Scanner;

public class SecondMaximum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of terms");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Number of terms must be positive.");
            return;
        }

        int[] values = new int[n];
        for (int i = 0; i < n; i++) {
            values[i] = sc.nextInt();
        }
        for (int value : values) {
            System.out.print(value + " ");
        }

        int maximum = 0;
        int secondMaximum = 0;
        boolean hasMaximum = false;
        boolean hasSecondMaximum = false;
        for (int value : values) {
            if (!hasMaximum || value > maximum) {
                if (hasMaximum) {
                    secondMaximum = maximum;
                    hasSecondMaximum = true;
                }
                maximum = value;
                hasMaximum = true;
            } else if (value < maximum && (!hasSecondMaximum || value > secondMaximum)) {
                secondMaximum = value;
                hasSecondMaximum = true;
            }
        }

        if (hasSecondMaximum) {
            System.out.println("\nSecond maximum: " + secondMaximum);
        } else {
            System.out.println("\nNo distinct second maximum.");
        }
    }
}
