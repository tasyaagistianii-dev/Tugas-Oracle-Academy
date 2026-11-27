package stringApp;

public class StringMethodsPractice {
    public static void main(String[] args) {
        // 1. Inisialisasi String & Escape Sequence
        String message = "Halo,\nSelamat datang di \"Oracle Academy\" Java!\tSemangat belajar.";
        System.out.println("--- Pesan dengan Escape Sequence ---");
        System.out.println(message);
        System.out.println();

        // 2. Penggunaan Method String
        String text = "Java Fundamentals";
        
        System.out.println("--- Demonstrasi Method String ---");
        System.out.println("Teks asli: " + text);
        System.out.println("Panjang string (length): " + text.length());
        System.out.println("Karakter pada indeks ke-0 (charAt): " + text.charAt(0));
        System.out.println("Indeks huruf 'F' (indexOf): " + text.indexOf('F'));
        System.out.println("Memotong teks (substring 0-4): " + text.substring(0, 4));
        System.out.println("Ubah ke huruf besar (toUpperCase): " + text.toUpperCase());
        System.out.println();

        // 3. Perbandingan String (equals vs compareTo)
        String strA = "Java";
        String strB = "java";

        System.out.println("--- Perbandingan String ---");
        System.out.println("Apakah strA equals strB? " + strA.equals(strB)); // false (karena case-sensitive)
        System.out.println("Apakah strA equalsIgnoreCase strB? " + strA.equalsIgnoreCase(strB)); // true
        System.out.println("Hasil compareTo strA dan strB: " + strA.compareTo(strB)); // bernilai negatif karena 'J' dan 'j' berbeda ASCII
    }
}