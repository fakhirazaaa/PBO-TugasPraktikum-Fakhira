package soal5;

public class Main {
    public static void main(String[] args) {
        PersegiPanjang luar = new PersegiPanjang(10, 5);
        PersegiPanjang dalam = new PersegiPanjang(8, 4);

        Soal5 s5 = new Soal5();
        System.out.println("Luas bidang berwarna hitam = " + s5.luasHitam(luar, dalam));
    }
}