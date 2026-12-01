package jobsheet10;
import java.util.Scanner;
public class BioskopWithScanner05 {
    public static void main(String[] args) {
        Scanner reyhan = new Scanner (System.in);
        int baris, kolom;
        String nama, pilihan;
        String[][] penonton = new String[4][2];

        while (true) {
          System.out.println("Masukkan nama: ");
          nama = reyhan.nextLine(); 
          System.out.print("Masukkan baris: "); 
          baris = reyhan.nextInt(); 
          System.out.print("Masukkan kolom: "); 
          kolom = reyhan.nextInt(); 
          reyhan.nextLine(); 
          penonton[baris - 1][kolom - 1] = nama; 
   
          System.out.print("Input penonton lainnya? (y/n): "); 
          pilihan = reyhan.nextLine(); 
   
          if (pilihan.equalsIgnoreCase("n")) { 
             break; 
          }
      
        }
    }
}
