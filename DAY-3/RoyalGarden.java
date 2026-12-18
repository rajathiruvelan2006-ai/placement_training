import java.util.Locale;
import java.util.Scanner;

class RoyalGarden {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double gardenRadius = sc.nextDouble();
        double fountainRadius = sc.nextDouble();
        double pathWidth = sc.nextDouble();
        double tileCost = sc.nextDouble();
        double grassCost = sc.nextDouble();

        double outerPathRadius = fountainRadius + pathWidth;
        double pathwayArea = Math.PI
                * (outerPathRadius * outerPathRadius - fountainRadius * fountainRadius);
        double grassArea = Math.PI
                * (gardenRadius * gardenRadius - outerPathRadius * outerPathRadius);
        double totalCost = pathwayArea * tileCost + grassArea * grassCost;

        System.out.printf(Locale.US, "Pathway Area: %.2f%n", pathwayArea);
        System.out.printf(Locale.US, "Grass Area: %.2f%n", grassArea);
        System.out.printf(Locale.US, "Total Cost: %.2f%n", totalCost);
    }
}
