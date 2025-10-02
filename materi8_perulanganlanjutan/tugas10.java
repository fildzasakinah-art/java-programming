package materi8_perulanganlanjutan;
import java.util.Scanner;

public class tugas10 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.print("input: ");
        int n = input.nextInt();
    

        System.out.println("Output: ");
        for (int i = 1; i <= n; i++) {
            //Membuat perulangan luar (outer loop) dengan variabel i dari 1 hingga n. Setiap iterasi mewakili baris dalam pola kotak.


            for (int j = 1; j <= n; j++) {
                //Membuat perulangan dalam (inner loop) dengan variabel j dari 1 hingga n.
                if (i == 1 || i == n || j == 1 || j == n) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
                //Mengecek apakah posisi saat ini berada di tepi kotak (baris pertama/terakhir atau kolom pertama/terakhir).
                //Jika benar, maka cetak karakter bintang (*), membentuk bingkai kotak.
                //Jika salah, maka cetak spasi, sehingga bagian dalam kotak kosong.
            }
            System.out.println();
        }
    }
}
