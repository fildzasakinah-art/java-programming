package materi8_perulanganlanjutan;
import java.util.Scanner;

public class number_loop {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
       
        while (true) {
            //Memulai perulangan tak terbatas (infinite loop), karena kondisinya selalu benar (true).
            //Perulangan akan terus berjalan sampai ditemukan perintah break;.
        System.out.print("Ketikkan angka berapapun (kecuali 0): ");
        int angka = input.nextInt();
        
        if (angka == 0) {
            break;
            //Memeriksa apakah nilai angka yang dimasukkan pengguna adalah 0.
            //Jika benar, perintah break; dijalankan untuk menghentikan perulangan dan keluar dari blok while.
        }
            
        }
    }
}
