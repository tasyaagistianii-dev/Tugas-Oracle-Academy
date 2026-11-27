package fishApp;

public class Fish {
    // Instance variables (Soal No. 1)
    private String typeOfFish;
    private int friendliness;

    // No-argument constructor (Soal No. 2)
    public Fish() {
        this.typeOfFish = "Unknown";
        this.friendliness = 3;
    }

    // Parameterized constructor / Constructor Overloading (Soal No. 3)
    public Fish(String t, int f) {
        this.typeOfFish = t;
        this.friendliness = f;
    }

    // Method getFriendliness() (Soal No. 5)
    public int getFriendliness() {
        return friendliness;
    }

    public String getTypeOfFish() {
        return typeOfFish;
    }

    // Method nicestFish untuk 2 ikan (Soal No. 7)
    public static Fish nicestFish(Fish f1, Fish f2) {
        if (f1.getFriendliness() >= f2.getFriendliness()) {
            return f1;
        } else {
            return f2;
        }
    }

    // Variable argument method (Varargs) untuk membandingkan banyak ikan (Soal No. 8)
    public static Fish nicestFish(Fish... fishes) {
        if (fishes.length == 0) {
            return null;
        }
        Fish temp = fishes[0];
        for (int i = 1; i < fishes.length; i++) {
            if (fishes[i].getFriendliness() > temp.getFriendliness()) {
                temp = fishes[i];
            }
        }
        return temp;
    }
}