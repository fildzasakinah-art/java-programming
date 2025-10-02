package materi6_percabangan;

import java.util.Scanner;
//untuk memanggil kelas scanner dari java.util

//berada dalam file percabanganif2.java
public class percabanganif2 {
    public static void main(String[] args) {
        //membuat objek scanner untuk mengambil input dari user
       Scanner input = new Scanner(System.in);
       //meminta user untuk memasukkan total belanja dengan perintah system.out.print
       int belanja;

         System.out.println("Inputkan total belanja anda:   ");
         //meminta user untuk memasukkan sebuah total belanja dengan perintah system.out.println
            belanja = input.nextInt();
            if (belanja >= 50000) {
                //perintah benar jika total belanja lebih dari 500.000
                System.out.println("Selamat, anda mendapatkan hadiah gantungan kunci");
                //belanja lebih dari 500.000 maka akan mendapatkan gantungan kunci
            } else {
                int selisihbelanja = 50000 - belanja;
                //perintah untuk menampilkan pilihan lain jika total belanja kurang dari 500.000
                System.out.println("Maaf, belanja anda kurang dari Rp.500.000");
                //untuk memunculkan kalimat jika total belanja kurang dari 500.000
                System.out.println("Silahkan belanja lagi sebesar Rp." + selisihbelanja);
                //meminta user untuk berbelanja lagi sampai total belnjaan lebih dari 500.000
                System.out.println("Agar anda mendapatkan bonus gantungan kunci");
                //agar dapat bonus gantungan kunci harus lebih dadri 500.000
         }
    }
}
