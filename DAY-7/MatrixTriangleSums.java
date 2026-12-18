import java.util.Scanner;

public class MatrixTriangleSums {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            if (n < 0) {
                throw new IllegalArgumentException("Matrix size must not be negative.");
            }

            int[][] matrix = new int[n][n];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    matrix[i][j] = sc.nextInt();
                }
            }

            long upperSum = 0;
            long lowerSum = 0;
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (i < j) {
                        upperSum += matrix[i][j];
                    } else if (i > j) {
                        lowerSum += matrix[i][j];
                    }
                }
            }

            System.out.println("Upper sum: " + upperSum);
            System.out.println("Lower sum: " + lowerSum);
        }
    }
}
