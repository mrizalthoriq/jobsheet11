package jobsheet11;

import java.util.Scanner;

public class BankSampah24 {
    static double[] inputSetoran(int n) {
        Scanner sc = new Scanner(System.in);
        double[] setoran = new double[n];

        for (int i = 0; i < setoran.length; i++) {
            System.out.print("Masukkan berat setoran (Kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {

        for (int i = 0; i < setoran.length; i++) {
            System.out.printf("Berat setoran nasabah ke-%d: %.2f kg\n", (i+1), setoran[i]);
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
        int terbanyak = 0;
        for (int i = 0; i < setoran.length; i++) {
            if (setoran[i] > setoran[terbanyak]) {
                terbanyak = i;
            }
        }
        return terbanyak;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah nasabah: ");
        int n = sc.nextInt();

        double[] setoran = inputSetoran(n);

        System.out.println("\n--- Daftar Setoran ---");
        tampilSetoran(setoran);
        
        double total = totalSetoran(setoran);
        System.out.printf("\nTotal setoran seluruh nasabah: %.2f kg\n", total);

        System.out.println("\n--- Saldo Setiap Nasabah ---");
        for (int i = 0; i < setoran.length; i++) {
            double saldo = hitungSaldo(setoran[i], 3000);
            System.out.printf("Saldo nasabah ke-%d: Rp%.0f\n", (i + 1), saldo);
        }

        int terbanyak = nasabahTerbanyak(setoran);
        System.out.printf("\nNasabah dengan setoran terbanyak: Nasabah ke-%d (%.2f kg)\n", (terbanyak + 1), setoran[terbanyak]);

        sc.close();
    }
}