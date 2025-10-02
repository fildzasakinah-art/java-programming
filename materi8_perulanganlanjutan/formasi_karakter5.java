package materi8_perulanganlanjutan;
import java.util.Scanner;

public class formasi_karakter5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("input: ");
        int n = input.nextInt();

        System.out.println("Output: ");
        for (int i = 1; i <= n; i++){
            //Membuat perulangan luar (outer loop) dengan variabel i dari 1 hingga n, Setiap iterasi mewakili baris yang akan dicetak.
           for (int j = 1; j <= n; j++) {
            //Membuat perulangan dalam (inner loop) dengan variabel j dari 1 hingga n. Setiap iterasi mewakili kolom pada baris yang sedang dicetak.
            System.out.print("*  ");
            //Menampilkan karakter bintang (*) diikuti dengan dua spasi untuk membentuk pola kotak bintang pada layar.
           }
           System.out.println();
        }
    }
}
