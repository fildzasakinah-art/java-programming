package materi8_perulanganlanjutan;
import java.util.Scanner;

public class tugas13 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Input: ");
        int n = input.nextInt();

        System.out.println("Output: ");
        for (int i = 1; i <= n; i++) {
            //Membuat perulangan luar (outer loop) dengan variabel i dari 1 hingga n.
            for (int j = 1; j <= i; j++) {
                //Membuat perulangan dalam (inner loop) dengan variabel j dari 1 hingga i.
                System.out.print("*  ");
                //Menampilkan karakter bintang (*) diikuti dengan dua spasi pada layar.
            }
            System.out.println();
        }
    }
}
