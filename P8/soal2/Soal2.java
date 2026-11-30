package soal2;

public class Soal2 {
    int angka;
    int eksponen;

    public Soal2(int angka, int eksponen) {
        this.angka = angka;
        this.eksponen = eksponen;
    }

    public int hitung() {
        int hasil = 1;
        for (int i = 1; i <= eksponen; i++) {
            hasil = hasil * angka;
        }
        return hasil;
    }
}