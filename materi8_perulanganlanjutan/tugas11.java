package materi8_perulanganlanjutan;
import java.util.Scanner;

public class tugas11 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.print("Input: ");
        int n = input.nextInt();

        System.out.println("Output: ");
        for (int i = 1; i <= n; i++) {
            //Membuat perulangan luar (outer loop) dengan variabel i dari 1 hingga n.
            for(int j = 1; j <=n; j++) {
                //Membuat perulangan dalam (inner loop) dengan variabel j dari 1 hingga n.
                if(i == 1 || j == 1 || j == n || i == j) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
                //Mengecek apakah posisi (i, j) saat ini berada di baris pertama, kolom pertama, kolom terakhir, atau di garis diagonal utama (yaitu baris dan kolom sama).
                //Jika kondisi benar, maka cetak karakter bintang (* ) di posisi tersebut.
                //Jika kondisi salah, maka cetak dua spasi (  ) di posisi tersebut.
                //Dengan logika ini, pola yang dihasilkan adalah bingkai kotak dan diagonal utama (dari kiri atas ke kanan bawah).
            }
            System.out.println();
    }
}
}
