package app;

import model.BahanBaku;
import model.ItemKeranjang;
import model.KategoriMinuman;
import model.KategoriMakanan;
import model.Makanan;
import model.MenuItem;
import model.Minuman;
import model.Saus;
import model.Sambal;
import model.Struk;
import model.Transaksi;

//Demo tanpa GUI dan tanpa database: memperlihatkan empat prinsip OOP. Jalankan: java -cp out app.TesModel

public class TesModel {
    public static void main(String[] args) {
        Minuman kopi = new Minuman("M01", "Es Kopi Susu", 18000, KategoriMinuman.COFFEE, "L", "Ice");
        kopi.tambahTopping("Boba");
        kopi.tambahTopping("Jelly", 2);
        kopi.setLevelGula(50);
        kopi.setVarian("Ice");

        Makanan bowl = new Makanan("F03", "Nasi Ayam", 28000, KategoriMakanan.NASI, false, null, Sambal.MATAH);
        Makanan bowl1 = new Makanan("F01", "Chicken Rice Bowl", 28000, KategoriMakanan.NASI, false, Saus.BLACK_PEPPER, null);
        Transaksi t = new Transaksi();
        t.tambahItem(kopi, 1);
        t.tambahItem(bowl, 1);
        t.tambahItem(bowl1, 1);

        System.out.println("== Polymorphism: satu loop untuk semua jenis menu ==");
        for (ItemKeranjang ik : t.getItems()) {
            MenuItem m = ik.getItem();
            System.out.println(m.getTipe() + " -> " + m.detailPesanan() + " = " + m.hitungHarga());
        }
        System.out.println("Total: " + t.hitungAfterPajak());

        System.out.println("\n== Enkapsulasi: validasi di setter ==");
        try {
            kopi.setHargaDasar(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Ditolak: " + e.getMessage());
        }
        BahanBaku susu = new BahanBaku("Susu UHT", 2, "liter");
        try {
            susu.kurangiStok(5);
        } catch (IllegalStateException e) {
            System.out.println("Ditolak: " + e.getMessage());
        }

        System.out.println("\n== Struk digital ==");
        new Struk("TRX-00001", t, "Naila", 100000).cetak();
    }
}
