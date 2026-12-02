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

    public static void main(String[] args) {
        // daftarPengunjung("Ali", "Budi", "Citra");
        // daftarPengunjung("Andi");
        // daftarPengunjung("Doni", "Eti", "Fahmi", "Galih");
        // daftarPengunjung();
        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(tamu); 
    }   
}
