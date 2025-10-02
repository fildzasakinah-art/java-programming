package materi6_percabangan;
import java.util.Scanner;
//untuk memanggil kelas scanner dari java.util

public class pengolahAngka {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //membuat objek scanner untuk mengambil input dari user

        System.out.print("Inputkan Angka pertama: ");
        //meminta user untuk memasukkan angka pertama
        int angka1 = input.nextInt();

        System.out.print("Inputkan Angka Kedua:");
        int angka2 = input.nextInt();
        //mengambil input angka kedua dari user

        if(angka1 % 2 == 0) {
            //percabangan if untuk mengecek apakah angka pertama adalah bilangan genap
            System.out.println("Angka pertama: " + angka1 + "adalah BILANGAN GENAP");
            //jika angka pertama adalah bilangan genap maka akan mengeksekusi perintah yang ada di system.out.println
        }else {
            //jika percabangan if salah maka akan mengeksekusi perintah yang ada di else
            System.out.println("Angka pertama " + angka1 + "adalah BILANGAN GANJIL");
            //jika angka pertama adalah bilangan ganjil maka akan mengeksekusi perintah yang ada di system.out.println
        }
        
        if(angka2 % 2 == 0) {
            //percabangan if untuk mengecek apakah angka kedua adalah bilangan genap
            System.out.println("Angka kedua: " + angka2 + "adalah BILANGAN GENAP");
            //jika angka kedua adalah bilangan genap maka akan mengeksekusi perintah yang ada di system.out.println
        }else {
            //jika percabangan if salah maka akan mengeksekusi perintah yang ada di else
            System.out.println("Angka kedua: " + angka2 + "adalah BILANGAN GANJIL");
            //jika angka kedua adalah bilangan ganjil maka akan mengeksekusi perintah yang ada di system.out.println

        }
     }
}