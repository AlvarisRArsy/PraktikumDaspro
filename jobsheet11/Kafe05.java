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
        Menu(namaPelanggan, jamKunjung, member);

        System.out.print("\nMasukkan nomor menu yang ingin anda pesan: ");
        int pilihanMenu = reyhan.nextInt();
        System.out.print("Masukkan junmlah item yang ingin dipesan: ");
        int banyakItem = reyhan.nextInt();

        int totalBayar = hitungTotalHarga05(pilihanMenu, banyakItem);
        System.out.println("Total harga untuk pesanan anda: Rp" + totalBayar);
    }

     public static void Menu(String namaPelangan, int jamKunjung, String member) {
        System.out.println("Selamat datang " + namaPelangan + "!");
        System.out.println("Anda datang jam " + jamKunjung);
        if (member.equalsIgnoreCase("y") ) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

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
        int hargaTotal = hargaItems [pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

}
