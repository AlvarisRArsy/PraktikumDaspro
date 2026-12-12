package PembahasanLat15;
import java.util.Scanner;
public class Pegawai05 {
    public static void main(String[] args) {
        Scanner reyhan = new Scanner (System.in);
        int jmlPegawai, i, jamInput, totalJamPegawai, jamTerbanyak, hariTertinggi, maxTotalHari;
        String statusLembur, nama[];
        int jamKerja[][], totalPerHari[] = new int [5];

        System.out.println("Masukkan jumlah pegawai: ");
        jmlPegawai=reyhan.nextInt();
        reyhan.nextLine();

        nama = new String[jmlPegawai];
        jamKerja = new int[jmlPegawai][5];

        for (i = 0; i < jmlPegawai; i++) {
            System.out.println("Nama pegawai ke-" + (i+1) + ": ");
            nama[i]=reyhan.nextLine();
            for (int j = 0; j < 5; j++) {
                System.out.println("Jam kerja hari ke-" + (j+1) + ": ");
                jamInput=reyhan.nextInt();
                while (jamInput < 0 || jamInput > 12){
                    System.out.println("Jam kerja tidak valid, ulangi!");
                    System.out.println("Jam kerja hari ke-" + (j+1) + ": ");
                    jamInput = reyhan.nextInt();
                }

                jamKerja[i][j] = jamInput;
            }
            reyhan.nextLine(); 
            System.out.println("======================================");
        }

        for (i = 0; i < jmlPegawai; i++) {
            totalJamPegawai = 0;
            for (int j = 0; j < 5; j++) {
                totalJamPegawai += jamKerja[i][j];
                totalPerHari[j] += jamKerja[i][j];
            }
            jamTerbanyak = cariJamTerbanyak (jamKerja[i]);
            statusLembur = tentStatus (totalJamPegawai);
            System.out.println("Nama pegawai: " + nama[i]);
            System.out.println("Jam kerja terbanyak: " + jamTerbanyak);
            System.out.println("Status pegawai: " + statusLembur);
            System.out.println("======================================");
        }

        maxTotalHari = -1;
        hariTertinggi= 1;

        for (int j  = 0; j < 5; j++) {
            System.out.println("total jam kerja hari ke-" + (j+1) + ": " + totalPerHari[j]);
            if (totalPerHari[j] > maxTotalHari) {
                maxTotalHari = totalPerHari[j];
                hariTertinggi = j+1;
            }
        }
        System.out.println("======================================");
        System.out.println("Hari dengan jam kerja tertinggi: " + hariTertinggi);
        System.out.println("======================================");
        reyhan.close();
    }

    public static int cariJamTerbanyak (int jamKerja[]){
        int maxJam = 0;
        for (int i = 1; i < 5; i++) {
            if (jamKerja[i] > maxJam) {
                maxJam = jamKerja[i];
            }
        }
        return maxJam;
    }

    public static String tentStatus (int totalJamPegawai){
        String status;
        if (totalJamPegawai>40) {
            status="LEMBUR";
        } else {
            status="TIDAK LEMBUR";
        }
        return status;
    }
}
