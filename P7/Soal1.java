//1. Mekanisme Kelas Menjadi Objek dan Contoh Programnya
//Mekanisme:
//
//Deklarasi Class (Blueprint/Cetakan): Mendefinisikan atribut (fields/variabel) dan perilaku (methods) yang akan dimiliki oleh objek. Pada tahap ini memori untuk data objek belum dialokasikan.
//
//Instansiasi (new): Menggunakan kata kunci new diikuti pemanggilan konstruktor untuk mengalokasikan memori di heap dan menciptakan wujud nyata (instance) dari kelas tersebut.
//
//Referensi Objek: Variabel bertipe kelas menyimpan alamat referensi ke objek yang baru dibuat di memori.
//
//Akses Anggota: Melalui nama variabel objek dan operator titik (.), kita dapat mengisi/mengubah nilai atribut dan memanggil method milik objek tersebut.

class Mahasiswa {
    String nama;
    String prodi;

    void tampilkanData() {
        System.out.println("Nama  : " + nama);
        System.out.println("Prodi : " + prodi);
    }
}

public class Praktikum1 {
    public static void main(String[] args) {
        Mahasiswa mhs1 = new Mahasiswa();

        mhs1.nama = "Fakhira";
        mhs1.prodi = "Sistem Informasi";
        mhs1.tampilkanData();
    }
}