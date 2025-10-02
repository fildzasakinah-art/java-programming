package materi8_perulanganlanjutan;

public class formasi_angka1 {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            //Membuat perulangan luar (outer loop) dengan variabel i dari 1 sampai 5.
            //Perulangan ini mengatur baris yang akan dicetak.
            for(int j = 1; j <=5; j++) {
                //Membuat perulangan dalam (inner loop) dengan variabel j dari 1 sampai 5.
                //Perulangan ini mengatur kolom pada setiap baris.
                System.out.print(i + "\t");
                //Menampilkan nilai i diikuti dengan karakter tab (\t).
                //Baris ini akan mencetak nilai i sebanyak 5 kali pada satu baris, karena berada di dalam perulangan j.
            }
            System.out.println();
        }
    }
}
