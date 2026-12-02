package jobsheet10;
import java.util.Scanner;
public class Tugas05 {
    public static void main(String[] args) {
    Scanner reyhan = new Scanner(System.in);

        int[][] survei = new int[10][6];
        double totalKeseluruhan = 0;

        for (int i = 0; i < survei.length; i++) {
            System.out.println("\nResponden ke-" + (i + 1));

            for (int j = 0; j < survei[i].length; j++) {

                do {
                    System.out.print("Jawaban pertanyaan " + (j + 1) + " (1-5): ");
                    survei[i][j] = reyhan.nextInt();

                if (survei[i][j] < 1 || survei[i][j] > 5) {
                System.out.println("Input tidak valid! Masukkan angka 1-5.");
                }

                } while (survei[i][j] < 1 || survei[i][j] > 5);
            }
        }
        System.out.println("\n=== RATA-RATA SETIAP RESPONDEN ===");

        for (int i = 0; i < survei.length; i++) {

            int totalResponden = 0;

            for (int j = 0; j < survei[i].length; j++) {
                totalResponden += survei[i][j];
            }

            double rataResponden = (double) totalResponden / survei[i].length;

            System.out.println("Responden ke-" + (i + 1)
                    + " : " + rataResponden);
        }

        System.out.println("\n=== RATA-RATA SETIAP PERTANYAAN ===");

        for (int j = 0; j < survei[0].length; j++) {

            int totalPertanyaan = 0;

            for (int i = 0; i < survei.length; i++) {
                totalPertanyaan += survei[i][j];
            }

            double rataPertanyaan = (double) totalPertanyaan / survei.length;

            System.out.println("Pertanyaan ke-" + (j + 1)
                    + " : " + rataPertanyaan);
        }
        for (int i = 0; i < survei.length; i++) {
            for (int j = 0; j < survei[i].length; j++) {
                totalKeseluruhan += survei[i][j];
            }
        }

        double rataKeseluruhan =
                totalKeseluruhan / (survei.length * survei[0].length);

        System.out.println("\n=== RATA-RATA KESELURUHAN ===");
        System.out.println("Rata-rata keseluruhan = "
                + rataKeseluruhan);

        reyhan.close();
    }
}
