package soal3;

public class Soal3 {
    int desimal;

    public Soal3(int desimal) {
        this.desimal = desimal;
    }

    public String keBiner() {
        if (desimal == 0) {
            return "0";
        }
        int temp = desimal;
        String biner = "";
        while (temp > 0) {
            int sisa = temp % 2;
            biner = sisa + biner;
            temp = temp / 2;
        }
        return biner;
    }
}