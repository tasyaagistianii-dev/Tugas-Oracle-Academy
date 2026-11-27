package cardApp;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Card> hand = new ArrayList<>();

        // Membuat dua kartu acak pertama (Soal No. 7)
        int suitNumber1 = (int) (Math.random() * 4.0 + 1);
        int faceNumber1 = (int) (Math.random() * 13.0 + 1);
        Card card1 = new Card(suitNumber1, faceNumber1);

        int suitNumber2 = (int) (Math.random() * 4.0 + 1);
        int faceNumber2 = (int) (Math.random() * 13.0 + 1);
        Card card2 = new Card(suitNumber2, faceNumber2);

        hand.add(card1);
        hand.add(card2);

        System.out.println("=== KARTU AWAL ANDA ===");
        System.out.println("1. " + card1);
        System.out.println("2. " + card2);

        // a. Tampilkan total nilai poin untuk dua kartu acak tersebut
        int totalPoints = card1.getPoints() + card2.getPoints();
        System.out.println("Total Poin Sementara: " + totalPoints);

        // b & c. Loop untuk menambahkan kartu hingga total poin > 21, pengguna berhenti, atau jumlah kartu mencapai 5
        while (hand.size() < 5 && totalPoints <= 21) {
            System.out.print("\nApakah Anda ingin kartu lagi? (y/n): ");
            String choice = scanner.nextLine().trim().toLowerCase();

            if (choice.equals("y")) {
                int newSuit = (int) (Math.random() * 4.0 + 1);
                int newFace = (int) (Math.random() * 13.0 + 1);
                Card newCard = new Card(newSuit, newFace);
                
                hand.add(newCard);
                totalPoints += newCard.getPoints();

                System.out.println("Kartu Baru: " + newCard);
                System.out.println("Daftar semua kartu di tangan (" + hand.size() + " kartu):");
                for (int i = 0; i < hand.size(); i++) {
                    System.out.println(" - " + hand.get(i));
                }
                System.out.println("Total Poin Sekarang: " + totalPoints);

                if (totalPoints > 21) {
                    System.out.println("Poin melebihi 21! Anda *Bust* (Kalah).");
                }
            } else {
                break;
            }
        }

        if (hand.size() == 5 && totalPoints <= 21) {
            System.out.println("\nSelamat! Anda mencapai batas maksimal 5 kartu tanpa melebihi 21!");
        }

        System.out.println("\nPermainan selesai. Terima kasih!");
        scanner.close();
    }
}