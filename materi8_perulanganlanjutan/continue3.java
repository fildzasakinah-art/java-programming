package materi8_perulanganlanjutan;
import java.util.Scanner;

public class continue3 {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    int angka;
    int total = 0;

    for (int i = 1; i <= 5; i++) {
        System.out.print("Masukkan angka ke-" + i + " : ");
        angka = input.nextInt();
        if (angka % 5 != 0) {
            //menampilkan pesan di layar agar pengguna memasukkan angka ke-i.
            continue;
        }
        total += angka;

    }

    System.out.println("Hasil penjumlahan adalah: " + total);
   }
 }