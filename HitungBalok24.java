package jobsheet11;
import java.util.Scanner;

public class HitungBalok24 {

    static int hitungLuas(int pnjg, int lbr) {
        int Luas = pnjg * lbr;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return  volume;
    }

    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    
    int p, l, t, L, vol;
    System.out.print("Masukkan panjang: ");
    p = sc.nextInt();
    System.out.print("Masukkan lebar: ");
    l = sc.nextInt();
    System.out.print("Masukkan tinggi: ");
    t = sc.nextInt();
    
    L = hitungLuas(p, l);
    vol = hitungVolume(t, p, l);
    
    System.out.println("Luas persegi panjang adalah  : " + L);
    System.out.println("Volume persegi panjang adalah: " + vol);
    sc.close();
    }
}