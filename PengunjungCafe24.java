package jobsheet11;

public class PengunjungCafe24 {

    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung: ");
        // for (int i = 0; i < namaPengunjung.length; i++) {
        //     System.out.println("- " + namaPengunjung[i]);
        // }
        System.out.println("Nomor Meja: " + nomorMeja);
        for (String string : namaPengunjung) {
            System.out.println("- " + string);
        }
    }

    public static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int itemHarga : harga) {
            total += itemHarga;
        }
        return total;
    }

    public static void main(String[] args) {
        // daftarPengunjung("Ali", "Budi", "Citra");
        // daftarPengunjung("Andi");
        // daftarPengunjung("Doni", "Eti", "Fahmi", "Galih");
        // daftarPengunjung();
        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(1, tamu);

        System.out.println("Total belanja 1 item: Rp" + hitungTotalBelanja(15000));
        System.out.println("Total belanja 3 item: Rp" + hitungTotalBelanja(15000, 20000, 12000));
        System.out.println("Total belanja 5 item: Rp" + hitungTotalBelanja(15000, 20000, 12000, 10000, 18000));
    
    }   
}
