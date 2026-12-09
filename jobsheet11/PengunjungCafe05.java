package jobsheet11;

public class PengunjungCafe05 {
    public static void main(String[] args) {
       String[] tamu = {"Ali", "Budi", "Citra"};
       daftarPengunjung(5, "Ali", "Budi", "Citra");
       System.out.println("Total 1 argumen = Rp " + hitungTotalBelanja(15000));

       System.out.println("Total 3 argumen = Rp " + hitungTotalBelanja(15000, 20000, 12000));

       System.out.println("Total 5 argumen = Rp " + hitungTotalBelanja(15000, 20000, 22000, 12000, 10000)); 
    }

    static void daftarPengunjung (int nomorMeja, String... namaPengunjung){
        System.out.println("Daftar Nama Pengunjung: ");
        System.out.println("Meja Nomor: " + nomorMeja);
        for (String nama : namaPengunjung) {
        System.out.println("- " + nama);
        }
    }
    public static int hitungTotalBelanja(int... harga) {
        int total = 0;

        for (int h : harga) {
        total += h;
        }

        return total;
    }
}
