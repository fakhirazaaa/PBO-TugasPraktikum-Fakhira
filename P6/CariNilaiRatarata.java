package P6;

import java.util.InputMismatchException;
import java.util.Scanner;

public class CariNilaiRatarata {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Masukkan jumlah bilangan: ");
            int n = input.nextInt();
            if (n <= 0) {
                System.out.println("Jumlah bilangan harus lebih dari 0.");
                return;
            }

            double[] angka = new double[n];
            double jumlah = 0;

            for (int i = 0; i < n; i++) {
                System.out.print("Masukkan bilangan ke-" + (i + 1) + ": ");
                angka[i] = input.nextDouble();
                jumlah += angka[i];
            }

            double rataRata = jumlah / n;
            System.out.println("Rata-rata bilangan: " + rataRata);

        } catch (InputMismatchException e) {
            System.out.println("Error: Input harus berupa bilangan! Silakan jalankan ulang program.");
        } finally {
            input.close();
        }
    }
}