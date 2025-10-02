package materi8_perulanganlanjutan;

public class formasi_angka2 {
    public static void main(String[] args) {

        for (int i = 1; i <= 5; i++) {
            // Membuat perulangan luar (outer loop) dengan variabel i dari 1 hingga 5 Setiap iterasi mewakili satu baris dalam tabel.
            for(int j = 1; j <= 5; j++) {
                //Membuat perulangan dalam (inner loop) dengan variabel j dari 1 hingga 5 Setiap iterasi mewakili satu kolom dalam tabel.


                System.out.print(i * j + "\t");
                //Menampilkan hasil perkalian antara i dan j, lalu diikuti dengan karakter tab (\t) Baris ini mencetak satu nilai pada satu baris tabel.
            }
            System.out.println();

        }
    }
}
