package operatorsApp;

import java.util.Scanner;

public class CircleCalculator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Meminta input jari-jari lingkaran dari pengguna
        System.out.print("Masukkan jari-jari lingkaran: ");
        double radius = in.nextDouble();

        // Menggunakan operator aritmatika dan class Math
        double area = Math.PI * Math.pow(radius, 2);
        double circumference = 2 * Math.PI * radius;

        // Menampilkan hasil perhitungan
        System.out.println("Luas lingkaran: " + area);
        System.out.println("Keliling lingkaran: " + circumference);

        in.close();
    }
}
