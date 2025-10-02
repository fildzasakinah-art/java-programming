package materi6_percabangan;

import java.io.BufferedReader;
//untuk memanggil kelas bufferedreader dari java.io
import java.io.IOException;
//untuk memanggil kelas ioexception dari java.io
import java.io.InputStreamReader;
//untuk memanggil kelas inputstreamreader dari java.io

//berada dalam file penentuanhargacelana.java
public class penentuanhargacelana {
    public static void main(String[] args) throws IOException {
        //fungsi throws IOException untuk menangani kesalahan input dan output
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        //membuat objek bufferedreader untuk mengambil input dari user
        
        System.out.print("Merknya apa: ");
        //meminta user untuk memasukkan merk celana=
        String merk = input.readLine();
        //mengambil input merk celana dari user

        int ukuran = 0;
        //variabel ukuran bertipe data integer dengan nilai awal 0
        int harga = 0;
        //variabel harga bertipe data integer dengan nilai awal 0

        if(merk.equals("ABC")) {
            //percabangan if untuk mengecek apakah merk yang diinputkan user adalah "ABC"
            System.out.print("Ukurannya apa: ");
            //meminta user untuk memasukkan ukuran celana
            ukuran = Integer.parseInt(input.readLine());
            //mengambil input ukuran celana dari user dan mengubahnya menjadi tipe data integer

            if(ukuran >= 26 && ukuran <= 30) {
                //percabangan if untuk mengecek apakah ukuran celana berada di antara 26 hingga 30
                harga = 160000;
                //jika ukuran celana berada di antara 26 hingga 30 maka harga celana adalah 160.000
            } else if (ukuran >= 31 && ukuran <= 34) {
                //percabangan else if untuk mengecek apakah ukuran celana berada di antara 31 hingga 34
                harga = 180000;
                //jika ukuran celana berada di antara 31 hingga 34 maka harga celana adalah 180.000
            }

            System.out.println("Merk: " + merk);
            //menampilakn merk celana yang diinputkan user
            System.out.println("Ukuran: " + ukuran);
            //menampilkan ukuran celana yang diinputkan user
            System.out.println("Harga: Rp. " + harga);
            //menampilkan harga celana berdasarkan merk dan ukuran yang diinputkan user
            
        }else if (merk.equals("DEF")) {
            //percabangan else if untuk mengecek apakah merk yang diinputkan user adalah "DEF"
            System.out.print("Ukurannya apa: ");
            //meminta user untuk memasukkan ukuran celana
            ukuran = Integer.parseInt(input.readLine());
            //mengambil input ukuran celana dari user dan mengubahnya menjadi tipe data integer

            if (ukuran >= 26 && ukuran <= 30) {
                //percabangan if untuk mengecek apakah ukuran celana berada di antara 26 hingga 30
                harga = 220000;
                //jika ukuran celana berada di antara 26 hingga 30 maka harga celana adalah 220.000
            } else if (ukuran >= 31 && ukuran <= 34) {
                //percabangan else if untuk mengecek apakah ukuran celana berada di antara 31 hingga 34
                harga = 220000;
                //jika ukuran celana berada di antara 31 hingga 34 maka harga celana adalah 250.000
            }

            System.out.println("Merk: " + merk);
            //menampilakn merk celana yang diinputkan user
            System.out.println("Ukuran: "+ ukuran);
            //menampilkan ukuran celana yang diinputkan user
            System.out.println("Harga: Rp. " + harga);
            //menampilkan harga celana berdasarkan merk dan ukuran yang diinputkan user
        } else {
            //percabangan else untuk menangani input merk yang tidak sesuai
            System.out.println("Maaf, tidak ada merk yang anda inputkan");
            //menampilkan pesan bahwa merk yang diinputkan tidak ada
        }

    }
}
