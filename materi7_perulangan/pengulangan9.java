package materi7_perulangan;
import java.util.Scanner;

public class pengulangan9 {
    public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            int hasil = 1;

            System.out.print("Nilai: ");
            //meminta user untuk memasukkan nilai
            int nilai = input.nextInt();

            while (nilai > 0) {
                hasil *= nilai;
                nilai--;
            //mengalikan semua angka dari nilai sampai 1.

            }

            System.out.println("Faktorial: " + hasil);
       
}
}