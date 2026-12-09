package jobsheet11;
public class HitungBalok05 {
    public static void main(String[] args) {

        int[][] balok = {
            {4, 3, 5},
            {6, 2, 4},
            {8, 5, 3}
        };
        for (int i = 0; i < balok.length; i++) {
            int p = balok[i][0];
            int l = balok[i][1];
            int t = balok[i][2];

            System.out.println("Balok " + (i + 1));
            System.out.println("Panjang = " + p +
                               ", Lebar = " + l +
                               ", Tinggi = " + t);
        L = hitungLuas(p,l);
        System.out.println("Luas persegi panjang adalah " + L);
        int lp = hitungLuasPermukaanBalok(p,l,t);
        System.out.println("Luas permukaan balok adalah " + lp);
        vol = hitungVolume(t,p,l);
        System.out.println("Volume balok adalah " + vol);
        reyhan.close();
        }
    }

    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b){
        int volume = hitungLuas(a,b)*tinggi;
        return volume;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }
}
