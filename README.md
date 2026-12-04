# Kafe Modern - Sistem Kasir & Gudang (Java Swing + MySQL)

Membutuhkan JDK 17 atau lebih baru dan MySQL 8 (atau MariaDB 10.5+).

## 1. Siapkan database
Jalankan `database/kafe_db.sql` di MySQL Workbench / phpMyAdmin / terminal:

    mysql -u root -p < database/kafe_db.sql

## 2. Atur koneksi
Buka `src/main/java/util/Koneksi.java`, sesuaikan USER dan PASS (bawaan: root, tanpa password).
Alternatif: set environment variable KAFE_DB_URL, KAFE_DB_USER, KAFE_DB_PASS.

## 3. Jalankan
Dengan Maven:

    mvn compile exec:java

Atau tanpa Maven (taruh mysql-connector-j-8.x.jar di folder lib/):

    javac -d out $(find src/main/java -name "*.java")
    java -cp "out:lib/*" app.Main          (Windows: java -cp "out;lib/*" app.Main)

Di NetBeans / IntelliJ: buka folder ini sebagai project, tambahkan mysql-connector-j sebagai library,
lalu jalankan kelas `app.Main`.

## Demo tanpa database
    java -cp out app.TesModel
Menampilkan polymorphism, enkapsulasi, dan struk digital di konsol.

## Struktur
    model/  MenuItem (abstract), Makanan, Minuman, Saus, KategoriMinuman, BahanBaku,
            Transaksi, Struk, Printable (interface), RekapTransaksi
    dao/    MenuDAO, TransaksiDAO, BahanDAO       (semua SQL ada di sini)
    util/   Koneksi, Format
    view/   FormUtama, PanelKasir, PanelMenu, PanelGudang, PanelRekap   (GUI)
    app/    Main, TesModel
