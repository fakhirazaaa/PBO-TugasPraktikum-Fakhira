package P6;

public class Soal9 {
    public static void main(String[] args) {
        int[] age = {12, 4, 5, 2, 6};

        // Cara 1: Perulangan for klasik (menggunakan indeks)
        System.out.println("Menggunakan for biasa:");
        for (int i = 0; i < age.length; i++) {
            System.out.println("age[" + i + "] = " + age[i]);
        }

        // Cara 2: Enhanced for (for-each)
        System.out.println("\nMenggunakan for-each:");
        for (int nilai : age) {
            System.out.println(nilai);
        }
    }
}