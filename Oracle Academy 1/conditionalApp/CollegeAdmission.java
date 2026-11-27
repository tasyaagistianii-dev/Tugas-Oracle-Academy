package conditionalApp;

import java.util.Scanner;

public class CollegeAdmission {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Apakah mahasiswa valedictorian atau salutatorian? (true/false): ");
        boolean isTopRank = scanner.nextBoolean();

        System.out.print("Masukkan jumlah total siswa di sekolah: ");
        int schoolSize = scanner.nextInt();

        System.out.print("Masukkan GPA mahasiswa: ");
        double gpa = scanner.nextDouble();

        System.out.print("Masukkan skor SAT mahasiswa: ");
        int satScore = scanner.nextInt();

        boolean admitted = false;

        if ((isTopRank && schoolSize >= 1400) ||
            (gpa >= 4.0 && satScore >= 1100) ||
            (gpa >= 3.5 && satScore >= 1300) ||
            (gpa >= 3.0 && satScore >= 1500)) {
            admitted = true;
        }

        if (admitted) {
            System.out.println("Selamat! Mahasiswa diterima di Mountville University.");
        } else {
            System.out.println("Mohon maaf, mahasiswa belum memenuhi kriteria penerimaan.");
        }

        scanner.close();
    }
}
