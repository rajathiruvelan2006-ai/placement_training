import java.util.Locale;
import java.util.Scanner;

public class RoyalGarden {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double gardenRadius = sc.nextDouble();
        double fountainRadius = sc.nextDouble();
        double pathWidth = sc.nextDouble();
        double tileCost = sc.nextDouble();
        double grassCost = sc.nextDouble();

        double pathOuterRadius = fountainRadius + pathWidth;
        if (fountainRadius < 0 || pathWidth < 0 || gardenRadius < pathOuterRadius
                || tileCost < 0 || grassCost < 0) {
            throw new IllegalArgumentException("Invalid garden dimensions or costs");
        }

        double pathwayArea = Math.PI
                * (pathOuterRadius * pathOuterRadius - fountainRadius * fountainRadius);
        double grassArea = Math.PI
                * (gardenRadius * gardenRadius - pathOuterRadius * pathOuterRadius);
        double totalCost = pathwayArea * tileCost + grassArea * grassCost;

        System.out.printf(Locale.US, "Pathway Area: %.2f%n", pathwayArea);
        System.out.printf(Locale.US, "Grass Area: %.2f%n", grassArea);
        System.out.printf(Locale.US, "Total Cost: %.2f%n", totalCost);
    }
}
