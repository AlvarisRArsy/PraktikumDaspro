package jobsheet11;
import java.util.Scanner;
public class TabungKerucut05 {
    static double luasLingkaran(double r) {
        return Math.PI * r * r;
    }

    static double volumeTabung(double r, double t) {
        return luasLingkaran(r) * t;
    }

    static double luasPermukaanTabung(double r, double t) {
        return 2 * Math.PI * r * (r + t);
    }

    static double volumeKerucut(double r, double t) {
        return volumeTabung(r, t) / 3.0;
    }

    public static void main(String[] args) {

        Scanner reyhan = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Luas Lingkaran");
            System.out.println("2. Volume Tabung");
            System.out.println("3. Luas Permukaan Tabung");
            System.out.println("4. Volume Kerucut");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = reyhan.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan jari-jari: ");
                    double r1 = reyhan.nextDouble();

                    System.out.println("Luas Lingkaran = "
                            + luasLingkaran(r1));
                    break;

                case 2:
                    System.out.print("Masukkan jari-jari: ");
                    double r2 = reyhan.nextDouble();

                    System.out.print("Masukkan tinggi: ");
                    double t2 = reyhan.nextDouble();

                    System.out.println("Volume Tabung = "
                            + volumeTabung(r2, t2));
                    break;

                case 3:
                    System.out.print("Masukkan jari-jari: ");
                    double r3 = reyhan.nextDouble();

                    System.out.print("Masukkan tinggi: ");
                    double t3 = reyhan.nextDouble();

                    System.out.println("Luas Permukaan Tabung = "
                            + luasPermukaanTabung(r3, t3));
                    break;

                case 4:
                    System.out.print("Masukkan jari-jari: ");
                    double r4 = reyhan.nextDouble();

                    System.out.print("Masukkan tinggi: ");
                    double t4 = reyhan.nextDouble();

                    System.out.println("Volume Kerucut = "
                            + volumeKerucut(r4, t4));
                    break;

                case 0:
                    System.out.println("Program selesai");
                    break;

                default:
                    System.out.println("Pilihan tidak valid");
            }

        } while (pilihan != 0);

        reyhan.close();
    }
}

