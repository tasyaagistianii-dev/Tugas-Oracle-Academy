package arrayApp;

import java.util.Scanner;

public class TestAverage {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Sesuai soal: terdapat 5 tes yang masing-masing bernilai 100 poin
        int[] scores = new int[5];
        double sum = 0;
        
        System.out.println("=== Program Penghitung Rata-rata Nilai Tes ===");
        
        // Menerima input 5 nilai tes dari pengguna
        for (int i = 0; i < scores.length; i++) {
            System.out.print("Masukkan nilai tes ke-" + (i + 1) + " (0-100): ");
            scores[i] = scanner.nextInt();
            sum += scores[i];
        }
        
        // Menghitung rata-rata
        double average = sum / scores.length;
        
        // Menampilkan hasil
        System.out.println("\n--- Hasil Rekapitulasi ---");
        System.out.print("Daftar nilai: ");
        for (int i = 0; i < scores.length; i++) {
            System.out.print(scores[i] + (i < scores.length - 1 ? ", " : ""));
        }
        System.out.println("\nRata-rata nilai mahasiswa adalah: " + average);
        
        scanner.close();
    }
}