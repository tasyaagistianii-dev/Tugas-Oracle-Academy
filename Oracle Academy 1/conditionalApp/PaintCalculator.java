package conditionalApp;

import java.util.Scanner;

public class PaintCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan tinggi ruangan (kaki): ");
        double height = scanner.nextDouble();

        System.out.print("Masukkan panjang ruangan (kaki): ");
        double length = scanner.nextDouble();

        System.out.print("Masukkan lebar ruangan (kaki): ");
        double width = scanner.nextDouble();

        // Hitung luas dinding (4 sisi) + langit-langit (tanpa lantai & jendela)
        double wallArea = 2 * (length * height) + 2 * (width * height);
        double ceilingArea = length * width;
        double totalArea = wallArea + ceilingArea;

        System.out.println("Total luas permukaan yang dicat: " + totalArea + " kaki persegi.");

        // Ember 5 liter = 1.500 sq ft ($15), Ember 1 liter = 300 sq ft ($4)
        int largeBuckets = (int) (totalArea / 1500);
        double remainder = totalArea % 1500;
        int smallBuckets = (int) Math.ceil(remainder / 300);

        double totalCost = (largeBuckets * 15) + (smallBuckets * 4);

        System.out.println("Ember 5 liter yang dibutuhkan: " + largeBuckets);
        System.out.println("Ember 1 liter yang dibutuhkan: " + smallBuckets);
        System.out.println("Total estimasi biaya cat: $" + totalCost);

        scanner.close();
    }
}