package jobsheet11;

import java.util.Scanner;

public class KubusLimas24 {
    static int luasPersegi(int s) {
        return s * s;
    }

    static int volumeKubus(int s, int t) {
        return luasPersegi(s) * t;
    }

    static int luasPermukaanKubus(int s) {
        return 6 * luasPersegi(s);
    }

    static double volumeLimasPersegi(int s, int t) {
        return luasPersegi(s) * t / 3;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int pilihan;
        do {
            System.out.println("\n===== PILIH MENU =====");
            System.out.println("1. Volume Kubus");
            System.out.println("2. Luas Permukaan Kubus");
            System.out.println("3. Volume Limas Persegi");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu (0-3): ");
            pilihan = sc.nextInt();

            if (pilihan == 1) {
                System.out.print("Masukkan panjang sisi kubus: ");
                int s = sc.nextInt();
                System.out.println("Volume Kubus: " + volumeKubus(s, s));
            } else if (pilihan == 2) {
                System.out.print("Masukkan panjang sisi kubus: ");
                int s = sc.nextInt();
                System.out.println("Luas Permukaan Kubus: " + luasPermukaanKubus(s));
            } else if (pilihan == 3) {
                System.out.print("Masukkan panjang sisi alas limas: ");
                int s = sc.nextInt();
                System.out.print("Masukkan tinggi limas: ");
                int t = sc.nextInt();
                System.out.println("Volume Limas Persegi: " + volumeLimasPersegi(s, t));
            } else if (pilihan != 0) {
                System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 0);

        System.out.println("Program selesai.");
        sc.close();
    }
}