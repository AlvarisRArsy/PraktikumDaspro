package abcd;
import java.util.Scanner;
public class latihanUas {
    public static void main(String[] args) {
        Scanner reyhan = new Scanner (System.in);
        int n,nilaiTertinggi, nilaiTerendah;
        double rata=0, total= 0;

        System.out.println("n: ");
        n=reyhan.nextInt();

        if (n < 1 || n > 10) {
            System.out.println("Error: banyak data harus 1 sampai 10");
            return;
        }
        int nilai [] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Masukkan nilai: ");
            nilai[i]=reyhan.nextInt();
            total+=nilai[i];
        }
        nilaiTertinggi=nilai[0];
        nilaiTerendah=nilai[0];

        for (int i = 0; i < nilai.length; i++) {
            if (nilai[i] > nilaiTertinggi) {
                nilaiTertinggi=nilai[i];
                int indeksTertinggi=i;
            }else if(nilai[i]<nilaiTerendah) {
                nilaiTerendah=nilai[i];
                int indeksTerendah = i;
            }
        }
        rata= total/n;
        System.out.print("Data: ");
        for (int i = 0; i < n; i++) {
            System.out.print(nilai[i] + " ");
        }
        System.out.println();
        System.out.println("Rata:" + rata);
        System.out.println("Nilai Tertinggi: " + nilaiTertinggi);
        System.out.println("Nilai Terendah: " + nilaiTerendah);
    }
}
