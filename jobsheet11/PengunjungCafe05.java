package jobsheet11;

public class PengunjungCafe05 {
    public static void main(String[] args) {
       String[] tamu = {"Ali", "Budi", "Citra"};
       daftarPengunjung(5, "Ali", "Budi", "Citra"); 
    }

    static void daftarPengunjung (int nomorMeja, String... namaPengunjung){
        System.out.println("Daftar Nama Pengunjung: ");
        System.out.println("Meja Nomor: " + nomorMeja);
        for (String nama : namaPengunjung) {
        System.out.println("- " + nama);
        }
    }
}
