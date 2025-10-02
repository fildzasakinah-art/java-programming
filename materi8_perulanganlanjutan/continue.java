package materi8_perulanganlanjutan;

public class continue {
    public static void main(String[] args) {

        for (int i = 1; i <= 20; i++) {
            //Membuat perulangan dengan variabel i dari 1 sampai 20
            if (i % 2 != 0) {
                //Memeriksa apakah i adalah bilangan ganjil (i % 2 != 0).
                //Jika benar, perintah continue; akan dijalankan, sehingga melewati sisa kode di dalam 
                //blok perulangan untuk iterasi saat itu (tidak mencetak angka ganjil).
                continue;
            }
            System.out.print(i + "\t");
        }
    }
}
