package jobsheet11;

public class RekapLaundry05 {
    static String[] layanan = {
        "Cuci Kering",
        "Cuci Setrika",
        "Setrika Saja",
        "Express"
    };

    static int[] harga = {
        6000, 8000, 5000, 12000
    };

    static int[][] inputData() {
        return new int[][]{
            {12, 15, 10, 18, 20, 25},
            {20, 18, 22, 15, 30, 35},
            {8, 5, 10, 7, 6, 12},
            {3, 6, 2, 5, 8, 10}
        };
    }

    static void tampilData(int[][] data) {

        System.out.printf("%-15s", "Layanan");

        String[] hari = {
            "Senin", "Selasa", "Rabu",
            "Kamis", "Jumat", "Sabtu"
        };

        for (String h : hari) {
            System.out.printf("%8s", h);
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s", layanan[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%8d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;

        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }

        return total;
    }

    static void layananTerbanyak(int[][] data) {

        int idxMax = 0;

        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i)
                    > totalPerLayanan(data, idxMax)) {
                idxMax = i;
            }
        }

        System.out.println("\nLayanan dengan total cucian tertinggi:");
        System.out.println(layanan[idxMax]
                + " = "
                + totalPerLayanan(data, idxMax)
                + " kg");
    }

    static int hariTersibuk(int[][] data) {

        int idxHari = 0;
        int totalMax = 0;

        for (int j = 0; j < data[0].length; j++) {

            int totalHari = 0;

            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }

            if (totalHari > totalMax) {
                totalMax = totalHari;
                idxHari = j;
            }
        }

        return idxHari;
    }

    static void hitungPendapatan(int[][] data) {

        double totalPendapatan = 0;

        System.out.println("\nPendapatan Tiap Layanan:");

        for (int i = 0; i < data.length; i++) {

            int totalKg = totalPerLayanan(data, i);
            double pendapatan = totalKg * harga[i];

            System.out.println(
                    layanan[i]
                    + " = Rp "
                    + pendapatan);

            totalPendapatan += pendapatan;
        }

        System.out.println("\nTotal Pendapatan 6 Hari = Rp "
                + totalPendapatan);
    }

    public static void main(String[] args) {

        int[][] data = inputData();

        tampilData(data);

        System.out.println("\nTotal Berat per Layanan:");

        for (int i = 0; i < layanan.length; i++) {
            System.out.println(
                    layanan[i]
                    + " = "
                    + totalPerLayanan(data, i)
                    + " kg");
        }

        layananTerbanyak(data);

        String[] hari = {
            "Senin", "Selasa", "Rabu",
            "Kamis", "Jumat", "Sabtu"
        };

        int idxHari = hariTersibuk(data);

        System.out.println("\nHari tersibuk: "
                + hari[idxHari]);

        hitungPendapatan(data);
        
    }
    
}
