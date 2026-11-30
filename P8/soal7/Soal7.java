package soal7;

public class Soal7 {
    int[] angka;

    public Soal7(int[] angka) {
        this.angka = angka;
    }

    public void isiBarisan(Soal7 obj) {
        int nilaiSaatIni = 6;[cite: 1, 2]
        for (int i = 0; i < obj.angka.length; i++) {
            obj.angka[i] = nilaiSaatIni;
            nilaiSaatIni = nilaiSaatIni * 2;
        }
    }

    public void tampilkan() {
        for (int i = 0; i < angka.length; i++) {
            System.out.print(angka[i]);
            if (i < angka.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}