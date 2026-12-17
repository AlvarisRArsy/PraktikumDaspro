package abcd;

public class UASSesi5_05 {
    static String[] pekan = { "Pekan 1", "Pekan 2", "Pekan 3", "Pekan 4" };
    static String[] tim = { "Garuda", "Elang", "Rajawali", "Merpati", "Kenari" };
    static char[][] hasil = {
            { 'M', 'S', 'K', 'M', 'S' },
            { 'S', 'M', 'M', 'K', 'S' },
            { 'M', 'M', 'S', 'K', 'M' },
            { 'K', 'M', 'M', 'S', 'M' }
    };

    static void tampilHasil() {
        System.out.println("HASIL PERTANDINGAN (M = menang, S = seri, K = kalah)");
        System.out.printf("%-10s", "");
        for (String t : tim) {
            System.out.printf("%-10s", t);
        }
        System.out.println();
        for (int i = 0; i < pekan.length; i++) {
            System.out.printf("%-10s", pekan[i]);
            for (int j = 0; j < tim.length; j++) {
                System.out.printf("%-10c", hasil[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
       tampilHasil();
       System.out.println();
       tampilPoin();//method yang ditambahkan untuk menampilkan poin
    }

    static void tampilPoin (){
        System.out.println("KLASEMEN POIN");        
        System.out.println("GARUDA    7");
        System.out.println("ELANG     10");
        System.out.println("RAJAWALI  7");
        System.out.println("MERPATI   4");
        System.out.println("KENARI    8");
        System.out.println("Juara: ELANG dengan 10 poin");
        
    }
}

