package materi8_perulanganlanjutan;

public class deret_fibonacci {
    public static void main(String[] args) {
        int deret = 1;
        int deretsebelumnya = 1;
        //Membuat variabel deretsebelumnya dan menginisialisasinya dengan nilai 1.
        int penjumlah = 0;
        //Membuat variabel penjumlah dan menginisialisasinya dengan nilai 0.

        while (true) {
        System.out.print(deret + " ");
        deret = deretsebelumnya + penjumlah;
        //Menghitung nilai deret berikutnya dengan menjumlahkan deretsebelumnya dan penjumlah.
        penjumlah = deretsebelumnya;
        //Mengisi variabel penjumlah dengan nilai deretsebelumnya nilai ini akan digunakan untuk perhitungan deret berikutnya.
        deretsebelumnya = deret;
        //Mengisi variabel deretsebelumnya dengan nilai deret yang baru saja dihitung.
         if (deret >= 200) {
            //Memeriksa apakah nilai deret sudah lebih besar atau sama dengan 200.
            //Jika benar, perintah break; dijalankan untuk menghentikan perulangan while.
            break;
         }
            
        }

    }
}
