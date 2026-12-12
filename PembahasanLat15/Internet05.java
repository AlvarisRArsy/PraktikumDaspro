package PembahasanLat15;
import java.util.Scanner;
public class Internet05 {
    public static void main(String[] args) {
        Scanner reyhan = new Scanner (System.in);

        double hasilUji[] = new double[5], rataRata;
        int jmlGagal, i;
        String status;

        jmlGagal=0;
        for (i = 0; i < 5; i++) {
            System.out.println("Hasil pegujian ke-" + (i+1) + " (Mbps): ");
            hasilUji[i]=reyhan.nextDouble();
            if (hasilUji[i]==0) {
                jmlGagal += 1;
            }
        }

        rataRata = hitungRataRata (hasilUji, jmlGagal);
        status = tentStatus (rataRata);
        System.out.println(" Jumlah pengujian yang gagal: " + jmlGagal);
        System.out.println("Rata Rata hasil pengujian: " + rataRata);
        System.out.println("Status jaringan: " + status);

        reyhan.close();

    }

    public static double hitungRataRata (double hasilUji[], int jmlGagal){
        double total=0, rata=0;
        int i, jmlBerhasi= hasilUji.length - jmlGagal;

        for (i = 0; i < 5; i++) {
            if (hasilUji[i] > 0) {
                total += hasilUji[i];
            }
            rata = total/jmlBerhasi;
        }

        if (jmlBerhasi == 0) {
            return 0;
        }
        return rata;
    }

    public static String tentStatus (double rata) {
        String status;
        if (rata >= 20) {
            status = "LAYAK";
        } else {
            status = "TIDAK LAYAK";
        }
        return status;
    }
}
