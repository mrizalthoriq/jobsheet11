package jobsheet11;

import java.util.Scanner;

public class HitungBalok24 {

    static int hitungLuas(int pnjg, int lbr) {
        int Luas = pnjg * lbr;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        int Lpermukaan = 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(t, l));
        return Lpermukaan;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int p, l, t, L, vol, Lpermukaan;
        System.out.print("Masukkan panjang: ");
        p = sc.nextInt();
        System.out.print("Masukkan lebar: ");
        l = sc.nextInt();
        System.out.print("Masukkan tinggi: ");
        t = sc.nextInt();

        L = hitungLuas(p, l);
        vol = hitungVolume(t, p, l);
        Lpermukaan = hitungLuasPermukaanBalok(p, l, t);
        System.out.println("Luas persegi panjang adalah : " + L);
        System.out.println("Volume persegi panjang adalah: " + vol);
        System.out.println("Luas permukaan balok adalah: " + Lpermukaan);

        sc.close();
    }
}

// static int kali2(int x) {
// return x * 2;
// }

// static int tambah(int a, int b) {
// return a + b;
// }

// static void cetak(int n) {
// for (int i = n; i > 0; i -= 2) {
// System.out.print(i + " ");
// }
// System.out.println();
// }
// // int a = kali2(3);
// // int b = tambah(a, kali2(1));
// // cetak(b);
// cetak(tambah(b, -a) + 1);
