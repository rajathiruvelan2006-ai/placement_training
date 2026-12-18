import java.util.Scanner;

public class MatrixTranspose {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int rows = sc.nextInt();
            int columns = sc.nextInt();
            if (rows < 0 || columns < 0) {
                throw new IllegalArgumentException("Matrix dimensions must not be negative.");
            }

            int[][] matrix = new int[rows][columns];
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < columns; j++) {
                    matrix[i][j] = sc.nextInt();
                }
            }

            for (int j = 0; j < columns; j++) {
                for (int i = 0; i < rows; i++) {
                    System.out.print(matrix[i][j] + (i == rows - 1 ? "" : " "));
                }
                System.out.println();
            }
        }
    }
}
