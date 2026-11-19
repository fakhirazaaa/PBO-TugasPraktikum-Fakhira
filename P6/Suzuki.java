package P6;


public class Suzuki {
    public static void main(String[] args) {
        String[] mobil = {"Tesla", "Suzuki", "Civic", "Mazda", "BMW"};

        for (int i = 0; i < mobil.length; i++) {
            if (mobil[i].equals("Suzuki")) {
                mobil[i] = "Toyota"; // Ubah sesuai kebutuhan
                System.out.println("indeks ke-" + i + " diubah menjadi: " + mobil[i]);
            }
        }
    }
}
