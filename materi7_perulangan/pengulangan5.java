package materi7_perulangan;

public class pengulangan5 {
    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            //pengulangan 1 sampai 100
            if (i % 2 == 1) {
                //Hanya menjalankan instruksi jika nilai i adalah ganjil (karena sisa bagi 2 sama dengan 1).
           System.out.println(i + " ");
            }
        }
    }
}
