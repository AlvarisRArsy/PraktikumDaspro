package jobsheet10;
import java.util.Scanner;
public class BioskopWithScanner05 {
    public static void main(String[] args) {
        Scanner reyhan = new Scanner(System.in);
        int baris, kolom, menu;
        String nama, pilihan;

        String[][] penonton = new String[4][2];

        do {
            System.out.println("\n=== MENU BIOSKOP ===");
            System.out.println("1. Input Data Penonton");
            System.out.println("2. Tampilkan Daftar Penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu : ");
            menu = reyhan.nextInt();
            reyhan.nextLine();

            if (menu == 1) {

                while (true) {

                    System.out.print("Masukkan nama: ");
                    nama = reyhan.nextLine();

                    System.out.print("Masukkan baris: ");
                    baris = reyhan.nextInt();

                    System.out.print("Masukkan kolom: ");
                    kolom = reyhan.nextInt();

                    reyhan.nextLine();

                    if (baris < 1 || baris > 4 || kolom < 1 || kolom > 2) {
                        System.out.println("Baris atau kolom tidak tersedia!");
                    } else if (penonton[baris - 1][kolom - 1] != null) {
                        System.out.println("Kursi sudah terisi penonton lain!");
                    } else {
                        penonton[baris - 1][kolom - 1] = nama;
                    }
                    System.out.print("Input penonton lainnya? (y/n): ");
                    pilihan = reyhan.nextLine();

                    if (pilihan.equalsIgnoreCase("n")) {
                        break;
                    }
                }
            } else if (menu == 2) {

                for (int i = 0; i < penonton.length; i++) {
                    System.out.print("Baris " + (i + 1) + ": ");

                    for (int j = 0; j < penonton[i].length; j++) {
                        if (penonton[i][j] == null) {
                            System.out.print("***\t");
                        } else {
                            System.out.print(penonton[i][j] + "\t");
                        }

                    }

                    System.out.println();
                }
            }

        } while (menu != 3);
        reyhan.close();
    }
}