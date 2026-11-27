package loopApp;

import java.util.Arrays;
import java.util.Scanner;

public class Anagram {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan kata/kalimat pertama: ");
        String str1 = scanner.nextLine();

        System.out.print("Masukkan kata/kalimat kedua: ");
        String str2 = scanner.nextLine();

        // Mengabaikan spasi, tanda baca, dan mengubah huruf menjadi lowercase (huruf kecil)
        String clean1 = str1.replaceAll("[^a-zA-Z]", "").toLowerCase();
        String clean2 = str2.replaceAll("[^a-zA-Z]", "").toLowerCase();

        boolean isAnagram = false;

        // Jika panjang karakter setelah dibersihkan sama, bandingkan isinya
        if (clean1.length() == clean2.length()) {
            char[] charArray1 = clean1.toCharArray();
            char[] charArray2 = clean2.toCharArray();

            Arrays.sort(charArray1);
            Arrays.sort(charArray2);

            isAnagram = Arrays.equals(charArray1, charArray2);
        }

        // Tampilkan hasil
        if (isAnagram) {
            System.out.println("Hasil: Keduanya ADALAH anagram!");
        } else {
            System.out.println("Hasil: Keduanya BUKAN anagram.");
        }

        scanner.close();
    }
}