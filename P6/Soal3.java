package P6;

import java.util.Arrays;
import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah elemen array: ");
        int n = input.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Elemen ke-" + i + ": ");
            arr[i] = input.nextInt();
        }

        int max = arr[0], idxMax = 0;
        int min = arr[0], idxMin = 0;
        int total = 0;
        int jumlahIndeksGanjil = 0;
        int jumlahIndeksGenap = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
                idxMax = i;
            }
            if (arr[i] < min) {
                min = arr[i];
                idxMin = i;
            }

            total += arr[i];

            if (i % 2 != 0) {
                jumlahIndeksGanjil += arr[i];
            } else {
                jumlahIndeksGenap += arr[i];
            }
        }

        double rataRata = (double) total / n;

        System.out.println("\n--- Hasil ---");
        System.out.println("Nilai terbesar: " + max + " (di indeks ke-" + idxMax + ")");
        System.out.println("Nilai terkecil: " + min + " (di indeks ke-" + idxMin + ")");
        System.out.println("Total semua elemen: " + total);
        System.out.println("Rata-rata: " + rataRata);
        System.out.println("Jumlah elemen berindeks ganjil: " + jumlahIndeksGanjil);
        System.out.println("Jumlah elemen berindeks genap: " + jumlahIndeksGenap);

        String statusGanjil = (jumlahIndeksGanjil % 2 == 0) ? "Genap" : "Ganjil";
        String statusGenap = (jumlahIndeksGenap % 2 == 0) ? "Genap" : "Ganjil";
        System.out.println("Status jumlah indeks ganjil (" + jumlahIndeksGanjil + "): " + statusGanjil);
        System.out.println("Status jumlah indeks genap (" + jumlahIndeksGenap + "): " + statusGenap);

        Arrays.sort(arr);
        System.out.println("Array setelah diurutkan: " + Arrays.toString(arr));

        input.close();
    }
}