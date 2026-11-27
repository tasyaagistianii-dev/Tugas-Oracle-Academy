package cardApp;

public class Card {
    String suit, name;
    int points;

    // Constructor untuk menginisialisasi kartu berdasarkan nomor suit dan face
    Card(int suitNumber, int faceNumber) {
        // Menentukan jenis kartu (suit)
        switch (suitNumber) {
            case 1: suit = "Hearts"; break;
            case 2: suit = "Diamonds"; break;
            case 3: suit = "Clubs"; break;
            case 4: suit = "Spades"; break;
            default: suit = "Unknown"; break;
        }

        // Menentukan nama dan poin kartu berdasarkan angka wajah (faceNumber)
        switch (faceNumber) {
            case 1:
                name = "Ace";
                points = 11; // Biasanya Ace bernilai 11 dalam permainan kartu dasar
                break;
            case 11:
                name = "Jack";
                points = 10;
                break;
            case 12:
                name = "Queen";
                points = 10;
                break;
            case 13:
                name = "King";
                points = 10;
                break;
            default:
                name = String.valueOf(faceNumber);
                points = faceNumber; // Kartu 2-10 bernilai sesuai angkanya
                break;
        }
    }

    // Method Getter
    public String getSuit() {
        return suit;
    }

    public String getName() {
        return name;
    }

    public int getPoints() {
        return points;
    }

    // Method toString untuk menampilkan representasi teks dari kartu
    public String toString() {
        return name + " of " + suit + " (Poin: " + points + ")";
    }
}