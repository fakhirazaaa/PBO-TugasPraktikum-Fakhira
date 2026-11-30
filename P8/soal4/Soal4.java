package soal4;

public class Soal4 {
    double harga;
    int jumlah;
    double diskon;

    public Soal4(double harga) {
        this.harga = harga;
        this.jumlah = 1;
        this.diskon = 0;
    }

    public Soal4(double harga, int jumlah) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = 0;
    }

    public Soal4(double harga, int jumlah, double diskon) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = diskon;
    }

    public double totalHarga() {
        double subtotal = harga * jumlah;
        double potongan = subtotal * (diskon / 100);
        return subtotal - potongan;
    }
}