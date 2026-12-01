package jobsheet11;

import java.util.Scanner;

public class Kafe24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nama pelanggan: ");
        String namaPelanggan = sc.nextLine();
        System.out.print("Status member(y/n): ");
        String status = sc.nextLine();
        System.out.print("Jam kunjung: ");
        int jamKunjung = sc.nextInt();
        boolean isMember = status.equalsIgnoreCase("y");

        menu(namaPelanggan, isMember, jamKunjung);

        int totalBayar = 0;
        String lanjut;
        do {
            System.out.print("\nMasukkan nomor menu yang ingin anda pesan: ");
            int pilihanMenu = sc.nextInt();
            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
            } else {
                System.out.print("Masukkan jumlah item yang ingin di pesan: ");
                int banyakItem = sc.nextInt();
                sc.nextLine();
                totalBayar += hitungTotalHarga24(pilihanMenu, banyakItem);
            }
            System.out.print("Apakah anda ingin memesan menu lain? (y/n)");
            lanjut = sc.nextLine();

        } while (lanjut.equalsIgnoreCase("y"));

        System.out.println("Total harga untuk pesanan Anda: Rp." + totalBayar);

    }

    public static void menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yangg anda inginkan.");

    }

    public static int hitungTotalHarga24(int pilihanMenu, int banyakItem) {
        int hargaItem[] = { 15000, 20000, 22000, 12000, 10000, 18000 };

        int hargaTotal = hargaItem[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }
}
