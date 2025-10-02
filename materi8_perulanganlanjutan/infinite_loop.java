package materi8_perulanganlanjutan;

public class infinite_loop {
    public static void main(String[] args) {
        for (int i = 1; i > 0; i++) {
            //Membuat perulangan dengan variabel i yang dimulai dari 1 dan terus
            if ( i == 11) {
                //Operator == adalah operator pembanding untuk mengecek apakah dua nilai sama.
                //Jika salah (nilai i bukan 11), maka blok kode tersebut dilewati.
                break;
            }
            System.out.print(i + "\t");
        }
    }
}
