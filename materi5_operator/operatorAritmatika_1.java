package materi5_operator;
import java.util.Scanner;
//Memberikan perintah awal Scanner, untuk membaca input,
//Scanner memudahkan program untuk menerima input sebagai pengguna dan 
//memproses macam macam tipe data : integar, string, atau nilai desimal.

public class operatorAritmatika_1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // masukkan objek scanner untuk input.
        
        System.out.println("Inputkan alas: ");
        int alas = input.nextInt();
        //untuk membaca input sebagai string .

        System.out.println("Inputkan tinggi: ");
        int tinggi = input.nextInt();
        //----,,,,,---- integar.


        double luasSegitiga = 0.5 * (alas * tinggi);
        System.out.println("\nMaka Luas Segitiga = " + luasSegitiga);
        // sebagai penutup scanner karna telah selesai.
    }
}
