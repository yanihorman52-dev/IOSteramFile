package bagian3.kontak;

public class MainKontak {

    public static void main(String[] args) {

        // Membuat objek pengelola
        BukuKontak buku = new BukuKontak("kontak.txt");

        // Menambah kontak
        buku.tambahKontak(
                new Kontak(
                        "Andi",
                        "0811111",
                        "andi@gmail.com"));

        buku.tambahKontak(
                new Kontak(
                        "Budi",
                        "0822222",
                        "budi@gmail.com"));

        buku.tambahKontak(
                new Kontak(
                        "Citra",
                        "0833333",
                        "citra@gmail.com"));

        // Menampilkan data
        buku.tampilkanSemua();

        // Menyimpan ke file
        buku.simpanKeBerkas();

        System.out.println();

        // Membaca kembali dari file
        BukuKontak bukuLain = new BukuKontak("kontak.txt");

        bukuLain.muatDariBerkas();

        bukuLain.tampilkanSemua();

        System.out.println("Jumlah kontak: "
                + bukuLain.jumlahKontak());

        System.out.println();

        // Uji cari kontak
        bukuLain.cariKontak("Budi");

        System.out.println();

        // Uji hapus kontak
        bukuLain.hapusKontak("Andi");

        System.out.println();

        // Tampilkan lagi setelah dihapus
        bukuLain.tampilkanSemua();
    }
}