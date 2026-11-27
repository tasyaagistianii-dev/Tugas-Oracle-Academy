package conditionalApp;

import java.util.Scanner;

public class FinalExamRefactored {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        System.out.println("This program will determine if you can get out of the final exam.");
        System.out.println("Please answer the following questions.");
        
        System.out.println("What is your average in the class?");
        double average = reader.nextDouble();
        
        System.out.println("How many class lectures have you missed?");
        int daysAbsent = reader.nextInt();
        
        boolean exempt = false;

        // Menggabungkan kondisi dengan satu pernyataan if tunggal
        if ((average >= 90 && daysAbsent <= 3) || (average >= 80 && daysAbsent <= 0)) {
            exempt = true;
        }

        if (exempt) {
            System.out.println("Congratulations! You are exempt from the final exam.");
        } else {
            System.out.println("You are not exempt from the final exam.");
        }

        reader.close();
    }
}