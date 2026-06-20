// Nama : M.MAGHFIRLY
// NPM  : 2410010609

package tugas;

public class MainTugas {

    public static void main(String[] args) {

        // Array kategori (minimal 3)
        String[] kategori = {
            "Makanan",
            "Minuman",
            "Peralatan"
        };

        System.out.println("== Daftar Kategori ==");

        for (String k : kategori) {
            System.out.println("- " + k);
        }

        System.out.println();

        // Membuat gudang
        Gudang gudang = new Gudang("barang.txt");

        // Minimal 5 barang
        gudang.tambahBarang(
                new Barang("Beras", 15000, 20));

        gudang.tambahBarang(
                new Barang("Gula", 18000, 15));

        gudang.tambahBarang(
                new Barang("Kopi", 12000, 25));

        gudang.tambahBarang(
                new Barang("Teh", 10000, 10));

        gudang.tambahBarang(
                new Barang("Susu", 17000, 12));

        System.out.println("DATA SEBELUM DISIMPAN");
        gudang.tampilkanSemua();

        gudang.simpanKeBerkas();

        System.out.println();

        // Membuat objek baru
        Gudang gudangBaru =
                new Gudang("barang.txt");

        gudangBaru.muatDariBerkas();

        System.out.println();
        System.out.println("DATA HASIL MUAT FILE");

        gudangBaru.tampilkanSemua();

        System.out.println();
        System.out.println("Total Nilai Persediaan: Rp"
                + gudangBaru.totalNilai());
    }
}