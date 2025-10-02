package materi7_perulangan;
import java.util.Scanner;

public class pengulangan7 {
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         int penambahan = 2;
         int nilai = 3;

         //Nilai awal deret adalah 3.
//Nilai berikutnya selalu ditambah dengan penambahan mulai dari 2, lalu 3, 4, dst.
//Setiap kali iterasi, nilai penambahan bertambah 1.

         System.out.print("Masukkan jumlah deret: ");
            int jumlahDeret = input.nextInt();

            for (int i = 0; i < jumlahDeret; i++) {
                System.out.print(nilai + "\t");
                nilai += penambahan;
                penambahan++;
                //setiap angka berikutnya bertambah dengan nilai penambahan yang terus meningkat 1 setiap langkah, sebanyak jumlah deret yang diinput.
   
    
    }
}
}
