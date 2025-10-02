package materi8_perulanganlanjutan;
import java.util.Scanner;

public class tugas12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Input: ");
        int n = input.nextInt();

        System.out.println("Output: ");
        for (int i = 1; i <= n; i++){
            for (int j = 1; j <= n; j++) {
                if (i == 1 || i == n || j == 1 || j == n || i == j || j == n - (i - 1)) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

           //Mengecek apakah posisi saat ini memenuhi salah satu kondisi berikut:
            //i == 1 → Baris pertama
            //i == n → Baris terakhir
            //j == 1 → Kolom pertama
            //j == n → Kolom terakhir
            //i == j → Diagonal utama (dari kiri atas ke kanan bawah)
            //j == n - (i - 1) → Diagonal kedua (dari kanan atas ke kiri bawah)
            //ika benar, cetak bintang (* ) di posisi tersebut.
            //Jika salah, cetak dua spasi (  ).
            System.out.println();
        }
    }
}
