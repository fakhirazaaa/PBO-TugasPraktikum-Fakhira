package soal4;

public class Main {
    public static void main(String[] args) {
        Soal4 k1 = new Soal4(15000);
        Soal4 k2 = new Soal4(15000, 3);
        Soal4 k3 = new Soal4(15000, 3, 10);

        System.out.println("Total 1 (harga saja): " + k1.totalHarga());
        System.out.println("Total 2 (harga & jumlah): " + k2.totalHarga());
        System.out.println("Total 3 (lengkap + diskon 10%): " + k3.totalHarga());
    }
}