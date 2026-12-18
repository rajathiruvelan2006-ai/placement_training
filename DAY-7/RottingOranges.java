import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class RottingOranges {
    private static final int[] ROW_OFFSETS = {-1, 1, 0, 0};
    private static final int[] COLUMN_OFFSETS = {0, 0, -1, 1};

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int rows = sc.nextInt();
            int columns = sc.nextInt();
            if (rows < 0 || columns < 0) {
                throw new IllegalArgumentException("Grid dimensions must not be negative.");
            }

            int[][] grid = new int[rows][columns];
            Queue<int[]> rotten = new ArrayDeque<>();
            int fresh = 0;
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < columns; j++) {
                    grid[i][j] = sc.nextInt();
                    if (grid[i][j] == 1) {
                        fresh++;
                    } else if (grid[i][j] == 2) {
                        rotten.add(new int[]{i, j});
                    } else if (grid[i][j] != 0) {
                        throw new IllegalArgumentException("Grid cells must be 0, 1, or 2.");
                    }
                }
            }

            int minutes = 0;
            while (fresh > 0 && !rotten.isEmpty()) {
                int size = rotten.size();
                boolean rottedThisMinute = false;
                for (int i = 0; i < size; i++) {
                    int[] orange = rotten.remove();
                    for (int direction = 0; direction < ROW_OFFSETS.length; direction++) {
                        int nextRow = orange[0] + ROW_OFFSETS[direction];
                        int nextColumn = orange[1] + COLUMN_OFFSETS[direction];
                        if (nextRow >= 0 && nextRow < rows
                                && nextColumn >= 0 && nextColumn < columns
                                && grid[nextRow][nextColumn] == 1) {
                            grid[nextRow][nextColumn] = 2;
                            fresh--;
                            rottedThisMinute = true;
                            rotten.add(new int[]{nextRow, nextColumn});
                        }
                    }
                }
                if (rottedThisMinute) {
                    minutes++;
                }
            }

            System.out.println(fresh == 0 ? minutes : -1);
        }
    }
}
