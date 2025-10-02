package materi6_percabangan;

import java.util.Scanner;
//untuk memanggil kelas scanner dari java.util

public class ProgramPengolahAngka {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int angka1 = 0, angka2 = 0;
        //membuat objek scanner untuk mengambil input dari user

        System.out.println("Pilihan Menu:");
        //menampilkan pilihan menu kepada user
        System.out.println("1. Penentuan angka terbesar");
        //menampilkan pilihan menu 1 kepada user
        System.out.println("2. Penentuan angka ganjil dan genap");
        //menampilkan pilihan menu 2 kepada user
        System.out.print("Masukkan pilihan anda: ");
        //meminta user untuk memasukkan pilihan menu
        int pilihanmu = input.nextInt();
        //mengambil input pilihan menu dari user

        switch (pilihanmu) {
            //percabangan switch untuk mengecek pilihan menu yang dipilih oleh user
            case 1: 
            //jika user memilih pilihan menu 1 maka akan mengeksekusi perintah yang ada di case 1
                System.out.print("Inputkan angka pertama:");
                angka1 = input.nextInt();

                System.out.print("Inputkan Angka kedua: ");
                angka2 = input.nextInt();
                //mmengambil input angka kedua dari user

                if(angka1 > angka2) {
                    //percabangan if untuk mengecek apakah angka pertama lebih besar dari angka kedua
                System.out.println("Angka pertama: " + angka1 + " lebih besar dari angka kedua " + angka2);
                //jika angka pertama lebih besar dari angka kedua maka akan mengeksekusi perintah yang ada di system.out.println
                } else {
                    //jika percabangan if salah maka akan mengeksekusi perintah yang ada di else
                System.out.println("Angka kedua: " + angka2 + " lebih besar dari nangka pertama " + angka1);
                //jika angka kedua lebih besar dari angka pertama maka akan mengeksekusi perintah yang ada di system.out.println
              }
                break;
                //break berfungsi untuk menghentikan eksekusi setelah menemukan kecocokan pada salah satu case
            case 2: 
            //jika user memilih pilihan menu 2 maka akan mengeksekusi perintah yang ada di case 2
                System.out.print("Inputkan angka pertama: ");
                //meminta user untuk memasukkan angka pertama
                angka1 = input.nextInt();
                //mengambil input angka pertama dari user

                System.out.print("Inputkan angka kedua: ");
                angka2 = input.nextInt();

                if (angka1 % 2 == 0) {
                    //percabangan if untuk mengecek apakah angka pertama adalah bilangan genap
                    System.out.println("Angka pertama: " + angka1 + " adalah BILANGAN GENAP");
                } else {
                    //jika percabangan if salah maka akan mengeksekusi perintah yang ada di else
                    System.out.println("Angka pertama: " + angka1 + " adalah BILANGAN GANJIL");
                }

                if (angka2 % 2 == 0) {
                    //percabangan if untuk mengecek apakah angka kedua adalah bilangan genap
                    System.out.println("Angka kedua: " + angka2 + " adalah BILANGAN GENAP");
                } else {
                    //jika percabangan if salah maka akan mengeksekusi perintah yang ada di else
                    System.out.println("Angka kedua: " + angka2 + " adalah BILANGAN GANJIL");
                }
                break;
                //break berfungsi untuk menghentikan eksekusi setelah menemukan kecocokan pada salah satu case
                default:
                //default berfungsi untuk menangani kasus dimana pilihan menu yang dipilih oleh user tidak sesuai dengan case yang ada
                //jika pilihan menu yang dipilih oleh user tidak sesuai dengan case yang ada maka akan mengeksekusi perintah yang ada di system.out.println
                    System.out.println("Pilihan tidak tersedia");
        }
    }
}