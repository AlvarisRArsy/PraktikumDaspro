package PembahasanLat15;
import java.util.Scanner;
public class nilaiMhs05 {
    public static void main(String[] args) {
        Scanner reyhan=new Scanner (System.in);
        Scanner han=new Scanner (System.in);
        double kuis, uas, uts;
        double tugas[] = new double [5];
        double totalTugas=0, rataTugas, na;
        int i, jumlahMhs, jumlahlulus, jumlahTidaklulus;
        char tambah;
        String nama, status;  
        jumlahMhs=0;
        jumlahlulus=0;
        jumlahTidaklulus=0;
        
        
       do {
        totalTugas=0;
         System.out.print("Masukkan nama:");
         nama=han.nextLine();
         jumlahMhs++;
         do {
         System.out.print("masukkan nilai kuis :");
         kuis=reyhan.nextDouble();
         if (kuis < 0 || kuis > 100) {
             System.out.println("Nilai tidak valid");
         }
 
         } while (kuis < 0 || kuis > 100);
 
         do {
         System.out.print("masukkan nilai uts :");
         uts=reyhan.nextDouble();
         if (uts < 0 || uts > 100) {
             System.out.println("Nilai tidak valid");
         }
 
        } while (uts < 0 || uts > 100);
 
         do {
         System.out.print("masukkan nilai uas :");
         uas=reyhan.nextDouble();
         if (uas < 0 || uas > 100) {
             System.out.println("Nilai tidak valid");
         }
 
        } while (uas < 0 || uas > 100);
 
        for (i = 0; i < tugas.length; i++) {
 
         do {
         System.out.print("Masukkan nilai tugas " + (i+1) + ": ");
         tugas[i]=reyhan.nextDouble();
         if (tugas [i] < 0 || tugas [i] > 100) {
         System.out.println("Nilai tidak valid");
         }
         } while (tugas [i] < 0 || tugas [i] > 100);
 
         totalTugas += tugas[i];
        }   
 
        rataTugas= totalTugas/tugas.length;
        System.out.println("Rata rata nilai tugas: " + rataTugas);
 
        na=hitungNa(kuis, uts, uas, rataTugas);
        System.out.println("Nilai akhir :" +na);
        status=tentukanStatus(na);
        if (status.equals("LULUS")) {
            jumlahlulus++;
        } else {
            jumlahTidaklulus++;
        }
        System.out.println("Status kelulusan anda adalah: " + status);
        System.out.println("=========================================");

        System.out.println("Apakah ingin menambah mahasiswa?(y/t): ");
        tambah=reyhan.next().charAt(0);

       } while (tambah == 'y' || tambah == 'Y');
       System.out.println("Jumlah Mahasiswa : " +jumlahMhs);
       System.out.println("Jumlah mahasiswa yang lulus: " +jumlahlulus);
       System.out.println("Jumlah mahasiswa yang tidak lulus: " +jumlahTidaklulus);

       reyhan.close();
       han.close();
    }

    static double hitungNa (double kuis, double uts, double uas, double rataTugas) {
        double na=0.0;
        na=(0.35*kuis) + (0.15*uts) + (0.30*uas) + (0.20*rataTugas);
        return na;
    }

    static String tentukanStatus (double na){
        String status = "";
        if (na>50) {
            status= "LULUS";
        }else{
            status="TIDAK LULUS";
        }
        return status;
    }
}
