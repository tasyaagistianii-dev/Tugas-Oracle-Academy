package fishApp;

public class FishDemo {
    public static void main(String[] args) {
        // Soal No. 6: Menginisialisasi 2 ikan baru
        // Ikan 1: Nama/Referensi Amber, Jenis AngelFish, Keramahan 5
        Fish amber = new Fish("AngelFish", 5);
        
        // Ikan 2: Nama/Referensi James, Jenis Guppy, Keramahan 3
        Fish james = new Fish("Guppy", 3);

        System.out.println("=== INFORMASI IKAN ===");
        System.out.println("Ikan 1 (Amber) - Jenis: " + amber.getTypeOfFish() + ", Keramahan: " + amber.getFriendliness());
        System.out.println("Ikan 2 (James) - Jenis: " + james.getTypeOfFish() + ", Keramahan: " + james.getFriendliness());

        // Menguji method nicestFish dengan 2 parameter (Soal No. 7)
        Fish bestTwo = Fish.nicestFish(amber, james);
        System.out.println("\nIkan paling ramah (antara 2 ikan): " + bestTwo.getTypeOfFish() + 
                           " (Skor: " + bestTwo.getFriendliness() + ")");

        // Menguji method nicestFish dengan variable arguments / varargs (Soal No. 8 & 9)
        Fish extraFish = new Fish("Betta", 2);
        Fish bestMany = Fish.nicestFish(amber, james, extraFish);
        System.out.println("Ikan paling ramah dari beberapa ikan (Varargs): " + bestMany.getTypeOfFish() + 
                           " (Skor: " + bestMany.getFriendliness() + ")");
    }
}