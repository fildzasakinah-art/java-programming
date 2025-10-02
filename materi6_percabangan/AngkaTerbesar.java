package materi6_percabangan;
import java.util.Scanner;
//untuk memanggil kelas scanner dari java.util

public class AngkaTerbesar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //membuat objek scanner untuk mengambil input dari user

        System.out.print("Inputkan Angka Pertama:");
        //meminta user untuk memasukkan angka pertama
        int angka1 = input.nextInt();
        //mengambil input angka pertama dari user

        System.out.print("Inputkan Angka Kedua: ");
        int angka2 = input.nextInt();

        if(angka1 > angka2) {
            //percabangan if untuk mengecek apakah angka pertama lebih besar dari angka kedua
            System.out.println("Angka pertama: " + angka1 + "lebih besar dari angka kedua: " + angka2);
            //jika angka pertama lebih besar dari angka kedua maka akan mengeksekusi perintah yang ada di system.out.println
        }else {
            //jika percabangan if salah maka akan mengeksekusi perintah yang ada di else
            System.out.println("Angka kedua: " + angka2 + "lebih besar dari angka pertama: " + angka1);
            //jika angka kedua lebih besar dari angka pertama maka akan mengeksekusi perintah yang ada di system.out.println
        }
    }
 }