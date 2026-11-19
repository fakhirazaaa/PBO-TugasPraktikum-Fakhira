package P6;

class PekerjaThread extends Thread {
    private int id;

    public PekerjaThread(int id) {
        this.id = id;
    }

    @Override
    public void run() {
        System.out.println("Thread ke-" + id + " aktif (" + Thread.currentThread().getName() + ")");
    }
}

public class Soal8 {
    public static void main(String[] args) {
        int jumlahThread = 5; // Bisa diubah sebanyak mungkin sesuai kebutuhan
        PekerjaThread[] threads = new PekerjaThread[jumlahThread];

        for (int i = 0; i < jumlahThread; i++) {
            threads[i] = new PekerjaThread(i + 1);
            threads[i].start();
        }

        System.out.println("Thread utama selesai meluncurkan " + jumlahThread + " thread.");
    }
}