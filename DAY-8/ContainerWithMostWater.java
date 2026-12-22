import java.util.Scanner;

public class ContainerWithMostWater {
    private static long maxArea(int[] heights) {
        int left = 0;
        int right = heights.length - 1;
        long maxArea = 0;

        while (left < right) {
            long area = (long) Math.min(heights[left], heights[right]) * (right - left);
            maxArea = Math.max(maxArea, area);

            if (heights[left] <= heights[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxArea;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            if (n < 0) {
                throw new IllegalArgumentException("Number of heights must not be negative.");
            }

            int[] heights = new int[n];
            for (int i = 0; i < n; i++) {
                heights[i] = sc.nextInt();
                if (heights[i] < 0) {
                    throw new IllegalArgumentException("Heights must not be negative.");
                }
            }

            System.out.println(maxArea(heights));
        }
    }
}
