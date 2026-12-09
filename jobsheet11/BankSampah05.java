package jobsheet11;
import java.util.Scanner;
public class BankSampah05 {
    static Scanner reyhan = new Scanner(System.in);

    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = reyhan.nextDouble();
        }

        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("\nData Setoran Nasabah:");

        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + ": " + setoran[i] + " kg");
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;

        for (int i = 0; i < setoran.length; i++) {
            total += setoran[i];
        }

        return total;
    }

    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int indeksMax = 0;

        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[indeksMax]) {
                indeksMax = i;
            }
        }

        return indeksMax;
    }

    public static void main(String[] args) {

        System.out.print("Masukkan jumlah nasabah: ");
        int n = reyhan.nextInt();

        double[] setoran = inputSetoran(n);

        tampilSetoran(setoran);

        System.out.println("\nSaldo Tiap Nasabah:");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1)
                    + " = Rp "
                    + hitungSaldo(setoran[i], 3000));
        }

        System.out.println("\nTotal Setoran = "
                + totalSetoran(setoran) + " kg");

        int terbesar = nasabahTerbanyak(setoran);

        System.out.println("Nasabah dengan setoran terbesar adalah nasabah ke-"
                + (terbesar + 1)
                + " dengan setoran "
                + setoran[terbesar]
                + " kg");

        reyhan.close();
        
    }
}

