package materi6_percabangan;

import java.util.Scanner;
//untuk memanggil kelas scanner dari paket java.util

//berada di dalam file percabanganif.java
public class percabanganif {
    public static void main(String[] args) {
        //membuat objek scanner untuk mengambil input dari user
        Scanner input = new Scanner(System.in);
        int belanja;
        //bilangan bulat total belanja

        System.out.println("Inputkan total belanja anda:   ");
        // //meminta user untuk memasukkan sebuah total belanja dengan perintah system.out.println
        belanja = input.nextInt();
        // percabangan if akan mengecek apakah total belanja yang dimasukkan lebih dari 500000
        if (belanja >= 50000) {
            //memberikan perintah bahwa minimal belanja lebih dari Rp.500.000
            System.out.println("Selamat, anda mendapatkan hadiah gantungan kunci");
            //jika lebih dari Rp.500.000 maka memunculkan kata selamat mendapatkan gantungan kunci akan keluar
        }
    }
}
