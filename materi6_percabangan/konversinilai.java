package materi6_percabangan;
//bearada dalam folder materi6_percabangan

import java.util.Scanner;
//untuk memanggil kelas scanner dari java.util

public class konversinilai {
    //berada dalam file konversinilai.java
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       //membuat objek scanner untuk mengambil input dari user

       System.out.print("Inputkan score angka: ");
       //meminta user untuk memasukkan score angka
       int score = input.nextInt();
       String nilaihuruf;
       //perintah untuk menampilkan nilai huruf di system.out.println

       if (score >= 80 && score <= 100) {
           nilaihuruf = "A";
           //pilihan benar jika lebih dari 80 dan kurang dari 100 maka menoutputkan nilai "A"
        } else if (score >= 71 && score <= 80) {
            //pilihan lain jika nilai yang diinput kurang dari 80 dan lebih dari 70 maka outputnya nilai "B"
            nilaihuruf = "B";
        } else if (score >= 51 && score <= 70) {
            //pilihan lain jika nilai yang diinput kurang dari 70 dan lebih dari 50 maka outputnya nilai "C"
            nilaihuruf = "C";
        } else if (score >= 21 && score <= 50) {
            //pilihan lain jika nilai yang diinput kurang dari 50 dan lebih dari 20 maka outputnya nilai "D"
            nilaihuruf = "D";
        } else {
            //pilihan lain jika nilai yang diinput kurang dari 20 maka outputnya nilai "E"
            nilaihuruf = "E";
        }

        System.out.println("Nilainya adalah: " + nilaihuruf);
        //menampilkan nilai huruf dari angka yang diinputkan user
    }
}
