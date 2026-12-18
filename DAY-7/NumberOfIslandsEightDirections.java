import java.util.Scanner;

public class NumberOfIslandsEightDirections {
    private static final int[] ROW_OFFSETS = {-1, -1, -1, 0, 0, 1, 1, 1};
    private static final int[] COLUMN_OFFSETS = {-1, 0, 1, -1, 1, -1, 0, 1};

    private static void visit(int[][] grid, int row, int column) {
        if (row < 0 || column < 0 || row >= grid.length
                || column >= grid[0].length || grid[row][column] == 0) {
            return;
        }

        grid[row][column] = 0;
        for (int direction = 0; direction < ROW_OFFSETS.length; direction++) {
            visit(grid, row + ROW_OFFSETS[direction], column + COLUMN_OFFSETS[direction]);
        }
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int rows = sc.nextInt();
            int columns = sc.nextInt();
            if (rows < 0 || columns < 0) {
                throw new IllegalArgumentException("Grid dimensions must not be negative.");
            }

            int[][] grid = new int[rows][columns];
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < columns; j++) {
                    grid[i][j] = sc.nextInt();
                }
            }

            int islands = 0;
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < columns; j++) {
                    if (grid[i][j] == 1) {
                        islands++;
                        visit(grid, i, j);
                    }
                }
            }
            System.out.println(islands);
        }
    }
}
