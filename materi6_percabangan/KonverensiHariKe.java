package materi6_percabangan;
import java.util.Scanner;
//untuk memanggil kelas scanner dari java.util

//berada dalam file KonverensiHariKe.java
public class KonverensiHariKe {
    public static void main(String[] args) {
        //membuat objek scanner untuk mengambil input dari user
        Scanner input = new Scanner(System.in);

        System.out.print("Inputkan angka hari: ");
        //meminta user untuk memasukkan angka hari
        int angkahari = input.nextInt();
        //mengambil input angka hari dari user

        switch (angkahari) {
            //percabangan switch (berfungsi sebagai alternatif yang lebih ringkas dan terstruktur ) 
            //untuk mengecek nilai dari variabel angkahari
            case 1:
            //jika nilai angkahari adalah 1 maka akan mengeksekusi perintah yang ada di system.out.println
                System.out.println("Hari Minggu");
                break;
                //break berfungsi untuk menghentikan eksekusi setelah menemukan kecocokan pada salah satu case
            case 2: 
                System.out.println("Hari Senin");
                break;
            case 3:
                System.out.println("Hari Selasa");
                break;
            case 4: 
                System.out.println("Hari Rabu");
                break;
            case 5:
                System.out.println("Hari Kamis");
                break;
            case 6:
                System.out.println("Hari Jumat");
                break;
            case 7:
                System.out.println("Hari Sabtu");
            break;
            default:
                //default berfungsi untuk menangani kasus dimana nilai angkahari tidak sesuai dengan case yang ada
                //jika nilai angkahari tidak sesuai dengan case yang ada maka akan mengeksekusi perintah yang ada di system.out.println
                System.out.println("Angka yang anda inputkan tidak tersedia");
        }
    }
}
