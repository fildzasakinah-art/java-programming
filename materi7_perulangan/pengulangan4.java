package materi7_perulangan;

public class pengulangan4 {
    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            //pengulangan 1 sampai 100
            if (i % 2 == 0) {
                //hanya menjalankan blok instruksi jika i adalah angka genap (karena sisa bagi 2 sama dengan 0).
           System.out.println(i + " ");
            }
        }
    }
}