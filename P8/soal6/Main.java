package soal6;

public class Main {
    public static void main(String[] args) {
        int[] data = {80, 85, 90, 75};
        Soal6 s6 = new Soal6();
        DataNilai hasilObjek = s6.buatData(data);

        System.out.println("Rata-rata nilai = " + hasilObjek.rataRata());
    }
}