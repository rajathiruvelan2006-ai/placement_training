import java.util.Scanner;

public class SpiralNumberPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                int layer = Math.min(Math.min(row, col),
                        Math.min(size - row - 1, size - col - 1));
                int width = size - 2 * layer;
                int start = size * size - width * width + 1;
                int value;

                if (row == layer) {
                    value = start + col - layer;
                } else if (col == size - layer - 1) {
                    value = start + width - 1 + row - layer;
                } else if (row == size - layer - 1) {
                    value = start + 3 * (width - 1) - col + layer;
                } else {
                    value = start + 4 * (width - 1) - row + layer;
                }
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }
}
