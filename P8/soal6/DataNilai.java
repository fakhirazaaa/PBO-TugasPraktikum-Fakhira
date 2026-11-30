package soal6;

public class DataNilai {
    int[] nilai;

    public DataNilai(int[] nilai) {
        this.nilai = nilai;
    }

    public double rataRata() {
        int jumlah = 0;
        for (int i = 0; i < nilai.length; i++) {
            jumlah = jumlah + nilai[i];
        }
        return (double) jumlah / nilai.length;
    }
}