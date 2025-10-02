package materi7_perulangan;
import java.util.Scanner;

public class pengulangan11 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        String ganjil = "";
        String genap = "";

        System.out.print("Inputkan panjang deret: ");
        int deret = input.nextInt();

        int i = 1;
        do { 
            //Perulangan akan berjalan setidaknya sekali, lalu terus berulang selama i <= deret.
            if(i % 2 == 1) {
                //Jika nilai i adalah ganjil, tambahkan ke string ganjil.
                ganjil = ganjil + i + " ";
            } else {
                genap = genap + i + " ";
                //Jika nilai i adalah genap, tambahkan ke string genap.
            }
            i++;
        } while (i <= deret);

        System.out.println("Bilangan Ganjil: " + ganjil);
        System.out.println("Bilangan Genap: " + genap);
      
    }
}
