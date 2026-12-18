import java.util.Scanner;

public class LayeredPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();

        for (int row = 1; row <= size; row++) {
            for (int col = 1; col <= size; col++) {
                int top = row;
                int left = col;
                int bottom = size - row + 1;
                int right = size - col + 1;
                int layer = Math.min(Math.min(top, bottom), Math.min(left, right));
                System.out.print(layer);
            }
            System.out.println();
        }
    }
}
