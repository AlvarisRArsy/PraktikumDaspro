package jobsheet11;
import java.util.Scanner;
public class HitungBalok05 {
    public static void main(String[] args) {
        Scanner reyhan = new Scanner (System.in);
        int p, l, t, L, vol;

        System.out.println("masukkan panjang");
        p=reyhan.nextInt();
        System.out.println("Masukkan lebar");
        l=reyhan.nextInt();
        System.out.println("Masukkkan tinggi");
        t=reyhan.nextInt();

        L = hitungLuas(p,l);
        System.out.println("Luas persegi panjang adalah " + L);
        vol = hitungVolume(t,p,l);
        System.out.println("Volume balok adalah " + vol);
        reyhan.close();
    }

    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b){
        int volume = hitungLuas(a,b)*tinggi;
        return volume;
    }
}
