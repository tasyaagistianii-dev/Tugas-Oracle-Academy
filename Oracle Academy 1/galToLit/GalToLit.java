package galToLit;

import java.util.Scanner;

public class GalToLit {
    public static void main(String[] args) {
        // Mendeklarasikan instance Scanner untuk menerima input dari keyboard
        Scanner in = new Scanner(System.in);
        
        System.out.print("Masukkan jumlah galon yang ingin dikonversi: ");
        double gallons = in.nextDouble();
        double liters = 0;
        
        // Perhitungan konversi
        liters = gallons * 3.785;
        
        // Output hasil ke pengguna
        System.out.println(gallons + " gallons equals " + liters + " liters");
        
        // Menutup scanner untuk mencegah resource leak
        in.close();
    }
}