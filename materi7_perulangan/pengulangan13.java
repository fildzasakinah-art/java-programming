package materi7_perulangan;
import java.util.Scanner;

public class pengulangan13 {
    public static void main(String[] args) {
       Scanner input = new Scanner (System.in);
       int deret = 1;
       int deretsebelumnya = 1;
       int penjumlah = 0;
       System.out.print("Jumlah deret: ");
       int jumlahderet = input.nextInt();

       int i = 1;
       //variable deret 1
       do { 
        //do dan while Memulai blok perulangan do-while, yang akan dijalankan minimal sekali.
           System.out.print(deret + " ");
           deret= deretsebelumnya + penjumlah;
           //Menghitung nilai deret berikutnya dengan menjumlahkan deretsebelumnya dan penjumlah.
           penjumlah = deretsebelumnya;
           //Meng-update nilai penjumlah menjadi nilai deretsebelumnya untuk digunakan pada iterasi berikutnya.
           deretsebelumnya = deret;
           //Meng-update nilai deretsebelumnya menjadi nilai deret yang baru saja dihitung.
           i++;
           //Menambah nilai variabel penghitung i sebanyak 1, sebagai penanda
       } while (i <= jumlahderet);
       //Mengulangi blok perulangan selama nilai i kurang dari atau sama dengan jumlahderet
    }
}
