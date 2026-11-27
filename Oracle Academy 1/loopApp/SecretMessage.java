package loopApp;

import java.util.Scanner;

public class SecretMessage {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Program Pengurai Pesan Rahasia ===");
        System.out.println("Masukkan 10 angka rahasia satu per satu (Pilihan: 1 s.d. 7):");
        
        String decodedMessage = "";
        int count = 0;
        
        // Loop untuk meminta tepat 10 angka valid
        while (count < 10) {
            System.out.print("Masukkan angka ke-" + (count + 1) + ": ");
            int code = scanner.nextInt();
            
            char letter;
            boolean validCode = true;
            
            // Struktur switch untuk menerjemahkan angka ke huruf
            switch (code) {
                case 1: letter = 'D'; break;
                case 2: letter = 'W'; break;
                case 3: letter = 'E'; break;
                case 4: letter = 'L'; break;
                case 5: letter = 'H'; break;
                case 6: letter = 'O'; break;
                case 7: letter = 'R'; break;
                default:
                    System.out.println("Angka belum terpecahkan! Silakan masukkan angka lain.");
                    validCode = false;
                    letter = ' '; // nilai dummy
            }
            
            // Jika kode valid, tambahkan ke pesan dan hitung sebagai input sukses
            if (validCode) {
                decodedMessage += letter;
                count++;
            }
        }
        
        System.out.println("\nPesan rahasia berhasil diuraikan!");
        System.out.println("Hasil Pesan: " + decodedMessage);
        
        scanner.close();
    }
}