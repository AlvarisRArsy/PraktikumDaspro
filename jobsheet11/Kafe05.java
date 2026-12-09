package jobsheet11;
import java.util.Scanner;
public class Kafe05 {
    public static void main(String[] args) {
        Scanner reyhan = new Scanner (System.in);
        System.out.println("Masukkan nama anda:");
        String namaPelanggan=reyhan.next();
        System.out.println("Jam kunjung anda (jam saja, tanpa menit): ");
        int jamKunjung=reyhan.nextInt();
        System.out.println("apakah anda terdaftar sebagai member? (y/n)");
        String member=reyhan.next();
        Menu(namaPelanggan, jamKunjung);

        int totalBayar = 0;
        int pilihanMenu;

        do {

            System.out.print("\nMasukkan nomor menu (1-6, 0 untuk selesai): ");
            pilihanMenu = reyhan.nextInt();

            if (pilihanMenu == 0) {
                break;
            }

            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
                continue;
            }

            System.out.print("Masukkan jumlah item yang ingin dipesan: ");
            int banyakItem = reyhan.nextInt();

            totalBayar += hitungTotalHarga05(pilihanMenu, banyakItem);

        } while (true);
        reyhan.nextLine(); 

            System.out.print("Masukkan kode promo: ");
            String kodePromo = reyhan.nextLine();

            boolean isMember = member.equalsIgnoreCase("y");

            int diskon = hitungDiskon(totalBayar, kodePromo, isMember);
            int totalAkhir = totalBayar - diskon;

            System.out.println("\nTotal Harga  : Rp " + totalBayar);
            System.out.println("Diskon       : Rp " + diskon);
            System.out.println("Total Bayar  : Rp " + totalAkhir);
    }

     public static void Menu(String namaPelangan, int jamKunjung) {
        System.out.println("Selamat datang " + namaPelangan + "!");
        System.out.println("Anda datang jam " + jamKunjung);
        if (jamKunjung>13&&jamKunjung<17) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");        
        }
        
        System.out.println("=====MENU RESTO KAFE=====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("=========================");
        System.out.println("Silakan pilih menu yang anda inginkan. ");
    }

    public static int hitungTotalHarga05(int pilihanMenu, int banyakItem) {
        int [] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
                return 0;
            }

             return hargaItems[pilihanMenu - 1] * banyakItem;   
    }

    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
    int diskon = 0;

    if (kodePromo.equalsIgnoreCase("DISKON50")) {
        diskon += total * 50 / 100;
    } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
        diskon += total * 30 / 100;
    } else {
        System.out.println("Kode promo invalid");
    }

    if (isMember) {
        diskon += total * 10 / 100;
    }

    return diskon;
    }

}
