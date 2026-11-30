package soal7;

public class Main {
    public static void main(String[] args) {
        int[] wadah = new int[5];
        Soal7 s7 = new Soal7(wadah);

        s7.isiBarisan(s7);
        System.out.print("Barisan angka: ");
        s7.tampilkan();
    }
}