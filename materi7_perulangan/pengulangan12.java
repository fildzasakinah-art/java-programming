package materi7_perulangan;
import java.util.Scanner;

public class pengulangan12 {
    public static void main(String[] args) {
      Scanner input = new Scanner (System.in);
      int menu = 0;
      //untuk memulai menu dari 0
      do {
        System.out.println("--------------------------- ");
        System.out.println("Menu:\n1. Penjumlahan\n2. pengurangan\n3. keluar");
        System.out.print("Pilih menu: ");
        //untuk user memilih menu 1, 2, atau 3
        menu = input.nextInt();
        switch (menu) {
          case 1:
            System.out.println("Anda memilih penjumlahan");
            break;
          case 2:
            System.out.println("Anda memilih pengurangan");
            break;
          case 3:
            System.out.println("Program berhenti!");
            break;
        }

            System.out.println("\n");
            //Menampilkan baris kosong (newline) sebagai pemisah agar tampilan di layar lebih rapi dan mudah dibaca.
      
      }  while (menu != 3);
      //program mengulang menampilkan menu lagi, kecuali jika user memilih 3. Jika memilih 3, program berhenti.
      
    }
}
