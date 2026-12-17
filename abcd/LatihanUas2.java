package abcd;
import java.util.Scanner;
public class LatihanUas2 {
    static boolean nilaiValid(double nilai) {
        return nilai >= 0 && nilai <= 100;
    }

    static double hitungNilaiAkhir(double tugas, double uts, double uas) {
        return (0.3 * tugas) + (0.3 * uts) + (0.4 * uas);
    }

    static char tentukanGrade(double nilaiAkhir) {
        if (nilaiAkhir >= 80) {
            return 'A';
        } else if (nilaiAkhir >= 70) {
            return 'B';
        } else if (nilaiAkhir >= 60) {
            return 'C';
        } else {
            return 'D';
        }
    }

    static void cetakHasil(String nama, double nilaiAkhir, char grade) {
        System.out.println("===== NILAI AKHIR =====");
        System.out.println("Nama        : " + nama);
        System.out.println("Nilai Akhir : " + nilaiAkhir);
        System.out.println("Grade       : " + grade);
    }

    public static void main(String[] args) {
        Scanner reyhan = new Scanner(System.in);

        System.out.print("Masukkan nama mahasiswa: ");
        String nama = reyhan.nextLine();

        System.out.print("Masukkan nilai tugas: ");
        double tugas = reyhan.nextDouble();

        System.out.print("Masukkan nilai UTS: ");
        double uts = reyhan.nextDouble();

        System.out.print("Masukkan nilai UAS: ");
        double uas = reyhan.nextDouble();

        if (!nilaiValid(tugas) || !nilaiValid(uts) || !nilaiValid(uas)) {
            System.out.println("Error: nilai harus 0 sampai 100");
        } else {
            double nilaiAkhir = hitungNilaiAkhir(tugas, uts, uas);
            char grade = tentukanGrade(nilaiAkhir);
            cetakHasil(nama, nilaiAkhir, grade);
        }

        reyhan.close();
    }
}
