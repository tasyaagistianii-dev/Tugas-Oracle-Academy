package arrayApp;

import java.util.Scanner;

public class MatrixCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int[][] matrixA = new int[2][2];
        int[][] matrixB = new int[2][2];
        boolean hasA = false;
        boolean hasB = false;
        char choice;

        do {
            System.out.println("\n=== MENU KALKULATOR MATRIKS 2x2 ===");
            System.out.println("a. Masukkan Matriks A");
            System.out.println("b. Masukkan Matriks B");
            System.out.println("c. Tampilkan A + B");
            System.out.println("d. Tampilkan A - B");
            System.out.println("e. Tampilkan A * B");
            System.out.println("f. Keluar");
            System.out.print("Pilih opsi (a-f): ");
            
            choice = scanner.next().toLowerCase().charAt(0);

            switch (choice) {
                case 'a':
                    System.out.println("Masukkan 4 elemen untuk Matriks A (baris per baris):");
                    for (int i = 0; i < 2; i++) {
                        for (int j = 0; j < 2; j++) {
                            System.out.print("A[" + i + "][" + j + "]: ");
                            matrixA[i][j] = scanner.nextInt();
                        }
                    }
                    hasA = true;
                    break;

                case 'b':
                    System.out.println("Masukkan 4 elemen untuk Matriks B (baris per baris):");
                    for (int i = 0; i < 2; i++) {
                        for (int j = 0; j < 2; j++) {
                            System.out.print("B[" + i + "][" + j + "]: ");
                            matrixB[i][j] = scanner.nextInt();
                        }
                    }
                    hasB = true;
                    break;

                case 'c':
                    if (!hasA || !hasB) {
                        System.out.println("Peringatan: Masukkan Matriks A dan B terlebih dahulu!");
                        break;
                    }
                    System.out.println("Hasil A + B:");
                    for (int i = 0; i < 2; i++) {
                        for (int j = 0; j < 2; j++) {
                            int res = matrixA[i][j] + matrixB[i][j];
                            System.out.print(res + "\t");
                        }
                        System.out.println();
                    }
                    break;

                case 'd':
                    if (!hasA || !hasB) {
                        System.out.println("Peringatan: Masukkan Matriks A dan B terlebih dahulu!");
                        break;
                    }
                    System.out.println("Hasil A - B:");
                    for (int i = 0; i < 2; i++) {
                        for (int j = 0; j < 2; j++) {
                            int res = matrixA[i][j] - matrixB[i][j];
                            System.out.print(res + "\t");
                        }
                        System.out.println();
                    }
                    break;

                case 'e':
                    if (!hasA || !hasB) {
                        System.out.println("Peringatan: Masukkan Matriks A dan B terlebih dahulu!");
                        break;
                    }
                    System.out.println("Hasil A * B:");
                    int[][] resMul = new int[2][2];
                    for (int i = 0; i < 2; i++) {
                        for (int j = 0; j < 2; j++) {
                            resMul[i][j] = 0;
                            for (int k = 0; k < 2; k++) {
                                resMul[i][j] += matrixA[i][k] * matrixB[k][j];
                            }
                            System.out.print(resMul[i][j] + "\t");
                        }
                        System.out.println();
                    }
                    break;

                case 'f':
                    System.out.println("Keluar dari program. Terima kasih!");
                    break;

                default:
                    System.out.println("Opsi tidak valid. Silakan pilih a, b, c, d, e, atau f.");
            }

        } while (choice != 'f');

        scanner.close();
    }
}