package operatorsApp;

import java.util.Scanner;

public class TriangleCalculator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Menerima input alas dan tinggi segitiga
        System.out.print("Masukkan alas segitiga: ");
        double base = in.nextDouble();

        System.out.print("Masukkan tinggi segitiga: ");
        double height = in.nextDouble();

        // Menghitung luas segitiga menggunakan rumus A = (1/2) * b * h
        double area = 0.5 * base * height;

        // Menampilkan hasil
        System.out.println("Luas segitiga adalah: " + area);

        in.close();
    }
}