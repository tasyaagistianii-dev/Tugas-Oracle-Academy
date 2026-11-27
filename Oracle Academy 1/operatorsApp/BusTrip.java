package operatorsApp;

import java.util.Scanner;

public class BusTrip {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan jumlah orang yang mendaftar: ");
        int totalPeople = in.nextInt();

        int busCapacity = 45;
        int busesNeeded = totalPeople / busCapacity;
        int peopleInVans = totalPeople % busCapacity;

        System.out.println("Jumlah bus yang diperlukan: " + busesNeeded);
        System.out.println("Jumlah orang yang harus naik van: " + peopleInVans);

        in.close();
    }
}

