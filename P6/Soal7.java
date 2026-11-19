package P6;

class ThreadTugas extends Thread {
    private String namaThread;

    public ThreadTugas(String namaThread) {
        this.namaThread = namaThread;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(namaThread + " sedang berjalan - iterasi ke-" + i);
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                System.out.println(namaThread + " terganggu.");
            }
        }
    }
}

public class Soal7 {
    public static void main(String[] args) {
        ThreadTugas t1 = new ThreadTugas("Thread-Anak-1");
        t1.start();
    }
}