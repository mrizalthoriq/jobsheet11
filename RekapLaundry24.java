package jobsheet11;

import java.util.Scanner;

public class RekapLaundry24 {
    static int[][] inputData(String[] layanan, String[] hari) {
        Scanner sc = new Scanner(System.in);
        int[][] data = new int[layanan.length][hari.length];

        for (int i = 0; i < layanan.length; i++) {
            System.out.println("\n--- Input Berat Cucian: " + layanan[i] + " ---");
            for (int j = 0; j < hari.length; j++) {
                System.out.print("Hari " + hari[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
        return data;
    }

    static void tampilSeluruhData(int[][] data, String[] layanan, int[] harga, String[] hari) {
        System.out.println("\n================ REKAP BERAT CUCIAN (KG) ================");
        System.out.printf("%-16s | %-10s", "Layanan", "Harga/kg");
        for (int j = 0; j < hari.length; j++) {
            System.out.printf(" | %-6s", hari[j]);
        }
        System.out.println("\n-------------------------------------------------------------------------");

        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-16s | Rp%-8d", layanan[i], harga[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.printf(" | %-6d", data[i][j]);
            }
            System.out.println();
        }
        System.out.println("=========================================================================");
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void layananTertinggi(int[][] data, String[] layanan) {
        int idxTertinggi = 0;
        int beratTertinggi = totalPerLayanan(data, 0);

        for (int i = 1; i < layanan.length; i++) {
            int totalSekarang = totalPerLayanan(data, i);
            if (totalSekarang > beratTertinggi) {
                beratTertinggi = totalSekarang;
                idxTertinggi = i;
            }
        }
        System.out.println("\nLayanan dengan total berat tertinggi: " + layanan[idxTertinggi] + " (" + beratTertinggi + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxHariMax = 0;
        int totalHariMax = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (j == 0 || totalHari > totalHariMax) {
                totalHariMax = totalHari;
                idxHariMax = j;
            }
        }
        return idxHariMax;
    }

    static void tampilPendapatan(int[][] data, String[] layanan, int[] harga) {
        System.out.println("\n=== PENDAPATAN TIAP LAYANAN ===");
        int totalPendapatan = 0;

        for (int i = 0; i < layanan.length; i++) {
            int berat = totalPerLayanan(data, i);
            int pendapatan = berat * harga[i];
            totalPendapatan += pendapatan;
            System.out.printf("%-16s: %d kg x Rp%d = Rp%d\n", layanan[i], berat, harga[i], pendapatan);
        }
        System.out.println("Total pendapatan selama " + data[0].length + " hari: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah layanan: ");
        int jmlLayanan = sc.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jmlHari = sc.nextInt();
        sc.nextLine();

        String[] layanan = new String[jmlLayanan];
        int[] harga = new int[jmlLayanan];
        String[] hari = new String[jmlHari];

        System.out.println("\n=== INPUT DATA LAYANAN & HARGA ===");
        for (int i = 0; i < jmlLayanan; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine();
            System.out.print("Harga per kg " + layanan[i] + ": Rp");
            harga[i] = sc.nextInt();
            sc.nextLine();
        }

        System.out.println("\n=== INPUT NAMA HARI ===");
        for (int j = 0; j < jmlHari; j++) {
            System.out.print("Nama hari ke-" + (j + 1) + ": ");
            hari[j] = sc.nextLine();
        }

        int[][] data = inputData(layanan, hari);
        tampilSeluruhData(data, layanan, harga, hari);
        layananTertinggi(data, layanan);

        int idxSibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[idxSibuk]);

        tampilPendapatan(data, layanan, harga);

        sc.close();
    }
}