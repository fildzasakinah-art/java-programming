package materi8_perulanganlanjutan;
import java.util.Scanner;

public class tugas14 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int tinggi = input.nextInt();

        System.out.println("Output:");
        for (int i = 1; i >= tinggi; i--) {
            //Membuat perulangan luar (outer loop) dengan variabel i dari 1 sampai tinggi.
            for (int j = i; j <= tinggi; j++) {
                //Perulangan dalam pertama (j) berfungsi untuk mencetak spasi.
                //Dimulai dari j = i hingga j = tinggi - 1, sehingga pada baris ke-1 akan mencetak paling banyak spasi, dan semakin ke bawah spasi semakin sedikit.

                System.out.print(" ");
            }
            for (int k = 1; k<= (2 * i) - 1; k++) {
                //Perulangan dalam kedua (k) berfungsi untuk mencetak bintang (*).
                //Jumlah bintang pada setiap baris adalah (i * 2) - 1, sehingga baris pertama 1 bintang, baris kedua 3 bintang, dst.
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
