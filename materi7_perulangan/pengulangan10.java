package materi7_perulangan;
import java.util.Scanner;


public class pengulangan10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String jawabanUser = "";
       

        while (!jawabanUser.equalsIgnoreCase("ya"));
            System.out.print("Apakah anda yakin ingin keluar ? jawab (ya/tidak)? ");
            jawabanUser = input.nextLine();
            // jika jawaban user bukan ya, maka pengulangan akan terus dilakukan
            // jika jawaban user ya, maka pengulangan akan berhenti
        }
    }
    