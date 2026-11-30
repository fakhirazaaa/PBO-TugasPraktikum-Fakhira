package soal1;

public class Soal1 {
    int n;

    public Soal1(int n) {
        this.n = n;
    }

    public int hitung() {
        int hasil = 1;
        for (int i = 1; i <= n; i++) {
            hasil = hasil * i;
        }
        return hasil;
    }
}